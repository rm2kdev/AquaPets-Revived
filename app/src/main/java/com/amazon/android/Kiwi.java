package com.amazon.android;

import com.amazon.android.framework.prompt.PromptManager;
import com.amazon.android.framework.task.command.AbstractCommandTask;

/** Minimal compile stub for Amazon Appstore / Kiwi framework (not shipped in APK sources). */
public final class Kiwi {
    private static final PromptManager PROMPT_MANAGER = new PromptManager();

    private Kiwi() {}

    public static PromptManager getPromptManager() {
        return PROMPT_MANAGER;
    }

    public static void addCommandToCommandTaskPipeline(AbstractCommandTask task) {
        // no-op stub
    }

    public static boolean isSignedByKiwi(String payload, String signature) {
        return false;
    }
}
