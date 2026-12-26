package appeng.client.gui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class MathExpressionParserTest {

    @ParameterizedTest
    @CsvSource(value = {
            "1 + 2|3",
            "3 *4 |12",
            "1 + 2 * 3 |7",
            "1 - 6|-5",
            "1/3|0.333333",
            "23.4 + 0.6|24",
            "1 - -4|5",
            "1 + 4*3*2|25",
            "1/0|failed",
            "1/(1 - 1)|failed",
            "3 + 2 * 4 - 1 /2|10.5",
            "1 + (2 * (2 * (1 + 1)))|9",
            "arkazkdhz|failed",
            "1 + 2 3 7 - 1|failed",
            "2 + + 2|failed",
            "10e6|10000000",
            "1.5E3|1500",
            "5e-1|0.5",
            "1e19|failed",
            "1e|failed",
            "1k|1000",
            "1.5M|1500000",
            "2g|2000000000",
            "2 + 3k|3002",
            "(1 + 1)k|2000",
            "k|failed",
            "5!|120",
            "-3!|-6",
            "2^3!|64",
            "2.5!|failed",
            "21!|failed",
            "1g*1g*1g*1g|failed",
            "-1 -1|-2",
            "- (1 + 1)|-2",
            "2 * -1|-2",
            "2 -2|0",
            "-  1|-1",
            "-1|-1",
            "- - - - - 5|-5",
            "-(-(-(-2)))|2",
            "1 - -1|2",
            "1 + -(2|failed",
            "NaN|failed",
            "1 / 0|failed",
            "64/4|16",
            "-2^2|-4",
            "2^2*3|12",
            "2^3.1|failed",
            "2^31|failed",
            "2^3^4|4096", // a bit unusual but acceptable
            "2^30^30^30|failed",
            "2^-1|failed",
    }, delimiter = '|')
    void testThird(String expression, String expected) {

        DecimalFormat format = new DecimalFormat("#.######", DecimalFormatSymbols.getInstance(Locale.US));
        format.setParseBigDecimal(true);
        format.setNegativePrefix("-");

        var parsed = MathExpressionParser.parse(expression, format);
        if (parsed.isPresent()) {
            assertEquals(expected, format.format(parsed.get()));
        } else {
            assertEquals(expected, "failed");
        }

    }

}
