package appeng.integration.modules.jei;

import java.util.List;

import mezz.jei.api.runtime.IJeiRuntime;

import appeng.api.stacks.GenericStack;

final class JeiBookmarks {
    JeiBookmarks(IJeiRuntime runtime) {
    }

    boolean isAvailable() {
        throw new AssertionError();
    }

    List<GenericStack> read() {
        throw new AssertionError();
    }
}
