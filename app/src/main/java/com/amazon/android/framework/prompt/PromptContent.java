package com.amazon.android.framework.prompt;

/** Compile stub for Amazon Appstore prompt content. */
public class PromptContent {
    private final String title;
    private final String message;
    private final String buttonLabel;
    private final boolean visible;

    public PromptContent(String title, String message, String buttonLabel, boolean visible) {
        this.title = title;
        this.message = message;
        this.buttonLabel = buttonLabel;
        this.visible = visible;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public String getButtonLabel() {
        return buttonLabel;
    }

    public boolean show() {
        return visible;
    }
}
