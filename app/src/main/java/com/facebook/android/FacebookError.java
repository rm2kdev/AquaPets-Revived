package com.facebook.android;

public class FacebookError extends Exception {
    public FacebookError() {}
    public FacebookError(String message) {
        super(message);
    }
}
