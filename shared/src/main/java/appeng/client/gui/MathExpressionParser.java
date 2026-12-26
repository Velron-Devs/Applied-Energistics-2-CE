package appeng.client.gui;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Stack;

public class MathExpressionParser {
    private static final BigDecimal THIRTY = BigDecimal.valueOf(30);
    private static final BigDecimal ONE_BILLION = BigDecimal.valueOf(1e9);
    private static final BigDecimal THOUSAND = BigDecimal.valueOf(1_000);
    private static final BigDecimal MILLION = BigDecimal.valueOf(1_000_000);
    /**
     * Any number (entered or computed) with a larger magnitude than this makes the expression invalid.
     */
    private static final BigDecimal MAX_MAGNITUDE = new BigDecimal("1e30");
    private static final int MAX_SCIENTIFIC_EXPONENT = 18;
    private static final int MAX_FACTORIAL = 20;

    public static Optional<BigDecimal> parse(String expression, DecimalFormat decimalFormat) {
        // Parse using the Shunting Yard Algorithm

        List<Object> output = new ArrayList<>();
        Stack<Character> operatorStack = new Stack<>();
        boolean wasNumberOrRightBracket = false;

        for (int i = 0; i < expression.length();) {
            if (Character.isWhitespace(expression.charAt(i))) {
                i++;
                continue;
            }

            if (!wasNumberOrRightBracket && expression.charAt(i) != '-') {
                var position = new ParsePosition(i);
                // Scientific notation is handled by us, so the format must not see the exponent
                Number parsedNumber = decimalFormat.parse(expression.substring(0, findExponent(expression, i)),
                        position);
                if (position.getErrorIndex() == -1 && position.getIndex() > i) { // no error
                    if (!(parsedNumber instanceof BigDecimal decimal)) {
                        // NaN or infinity
                        return Optional.empty();
                    }
                    i = position.getIndex();

                    if (i < expression.length() && Character.toLowerCase(expression.charAt(i)) == 'e') {
                        int end = i + 1;
                        if (end < expression.length()
                                && (expression.charAt(end) == '+' || expression.charAt(end) == '-')) {
                            end++;
                        }
                        int digitsStart = end;
                        while (end < expression.length() && expression.charAt(end) >= '0'
                                && expression.charAt(end) <= '9') {
                            end++;
                        }
                        int digits = end - digitsStart;
                        if (digits == 0 || digits > 3) {
                            return Optional.empty();
                        }
                        int exponent = Integer.parseInt(expression.substring(digitsStart, end));
                        if (exponent > MAX_SCIENTIFIC_EXPONENT) {
                            return Optional.empty();
                        }
                        if (expression.charAt(i + 1) == '-') {
                            exponent = -exponent;
                        }
                        decimal = decimal.scaleByPowerOfTen(exponent);
                        i = end;
                    }

                    if (isTooLarge(decimal)) {
                        return Optional.empty();
                    }
                    output.add(decimal);
                    wasNumberOrRightBracket = true;
                    continue;
                }
            }

            // Postfix operators bind tightest, so they can be appended to the output right away
            if (wasNumberOrRightBracket) {
                char postfix = Character.toLowerCase(expression.charAt(i));
                if (postfix == 'k' || postfix == 'm' || postfix == 'g' || postfix == '!') {
                    output.add(postfix);
                    i++;
                    continue;
                }
            }

            char currentOperator = expression.charAt(i);
            if (currentOperator == '-' && !wasNumberOrRightBracket) {
                currentOperator = 'u'; // unitary minus
            }

            wasNumberOrRightBracket = false;

            switch (currentOperator) {
                case '(', 'u' -> {
                    operatorStack.push(currentOperator);
                }
                case ')' -> {
                    while (true) {
                        if (operatorStack.isEmpty()) {
                            return Optional.empty(); // mismatched parenthesis
                        }
                        char operator = operatorStack.pop();
                        if (operator == '(') {
                            break;
                        } else {
                            output.add(operator);
                        }
                    }
                    wasNumberOrRightBracket = true;
                }
                case '+', '-', '*', '/', '^' -> {
                    while (!operatorStack.isEmpty()) {
                        char operator = operatorStack.peek();
                        if (operator != '(' && precedenceCheck(operator, currentOperator)) {
                            operatorStack.pop();
                            output.add(operator);
                        } else {
                            break;
                        }
                    }
                    operatorStack.push(currentOperator);
                }
                default -> {
                    return Optional.empty();
                }

            }
            i++;

        }

        while (!operatorStack.isEmpty()) {
            output.add(operatorStack.pop());
        }

        Stack<BigDecimal> number = new Stack<>();

        for (Object object : output) {
            if (object instanceof BigDecimal bigDecimal) {
                number.push(bigDecimal);
            } else {
                char currentOperator = (char) object;
                if (currentOperator == 'k' || currentOperator == 'm' || currentOperator == 'g'
                        || currentOperator == '!') {
                    if (number.isEmpty()) {
                        return Optional.empty();
                    }
                    var value = applyPostfix(number.pop(), currentOperator);
                    if (value == null || isTooLarge(value)) {
                        return Optional.empty();
                    }
                    number.push(value);
                } else if (currentOperator != 'u') {
                    if (number.size() < 2) {
                        return Optional.empty();
                    } else {
                        BigDecimal right = number.pop();
                        BigDecimal left = number.pop();
                        switch (currentOperator) {
                            case '+' -> {
                                number.push(right.add(left));
                            }
                            case '*' -> {
                                number.push(right.multiply(left));
                            }
                            case '-' -> {
                                number.push(left.subtract(right));
                            }
                            case '/' -> {
                                if (right.compareTo(BigDecimal.ZERO) == 0) {
                                    return Optional.empty(); // division by zeroes
                                } else {
                                    number.push(left.divide(right, 8, RoundingMode.FLOOR));
                                }
                            }
                            case '^' -> {
                                right = right.stripTrailingZeros();
                                // if has a decimal part or is smaller than 0 -> nope
                                if (right.scale() > 0 || right.compareTo(BigDecimal.ZERO) < 0) {
                                    return Optional.empty();
                                }
                                // limit exponent to 30
                                if (right.compareTo(THIRTY) > 0) {
                                    return Optional.empty(); // exponent too big
                                }
                                // limit base number to 1e9
                                if (left.abs().compareTo(ONE_BILLION) > 0) {
                                    return Optional.empty(); // base number too big
                                }
                                number.push(left.pow(right.intValueExact()));
                            }
                            case '(', ')' -> {
                                return Optional.empty(); // should not have any remaining parenthesis in the stack
                            }
                            default -> {
                                throw new IllegalStateException("Unreachable character : " + currentOperator);
                            }
                        }
                        if (isTooLarge(number.peek())) {
                            return Optional.empty();
                        }
                    }
                } else {
                    if (number.isEmpty()) {
                        return Optional.empty();
                    } else {
                        number.push(number.pop().negate());
                    }
                }
            }
        }

        if (number.size() != 1) {
            return Optional.empty();
        } else {
            return Optional.of(number.pop().stripTrailingZeros());
        }

    }

    private static int findExponent(String expression, int from) {
        for (int i = from; i < expression.length(); i++) {
            if (Character.toLowerCase(expression.charAt(i)) == 'e') {
                return i;
            }
        }
        return expression.length();
    }

    private static boolean isTooLarge(BigDecimal value) {
        return value.abs().compareTo(MAX_MAGNITUDE) > 0;
    }

    /**
     * @return Null if the operator cannot be applied to the value.
     */
    private static BigDecimal applyPostfix(BigDecimal value, char operator) {
        return switch (operator) {
            case 'k' -> value.multiply(THOUSAND);
            case 'm' -> value.multiply(MILLION);
            case 'g' -> value.multiply(ONE_BILLION);
            case '!' -> {
                var integral = value.stripTrailingZeros();
                if (integral.scale() > 0 || integral.signum() < 0
                        || integral.compareTo(BigDecimal.valueOf(MAX_FACTORIAL)) > 0) {
                    yield null;
                }
                long result = 1;
                for (int i = 2; i <= integral.intValueExact(); i++) {
                    result *= i;
                }
                yield BigDecimal.valueOf(result);
            }
            default -> throw new IllegalArgumentException("Invalid Operator : " + operator);
        };
    }

    private static int getPrecedence(char operator) {
        return switch (operator) {
            case '^' -> -1;
            case 'u' -> 0;
            case '/', '*' -> 1;
            case '+', '-' -> 2;
            default -> throw new IllegalArgumentException("Invalid Operator : " + operator);
        };
    }

    private static boolean precedenceCheck(char first, char second) {
        return getPrecedence(first) <= getPrecedence(second);
    }

}
