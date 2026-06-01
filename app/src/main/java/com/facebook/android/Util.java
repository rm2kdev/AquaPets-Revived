package com.facebook.android;

import org.json.JSONException;
import org.json.JSONObject;

public final class Util {
    private Util() {}

    public static JSONObject parseJson(String raw) throws FacebookError {
        try {
            return new JSONObject(raw == null ? "{}" : raw);
        } catch (JSONException e) {
            throw new FacebookError(e.getMessage());
        }
    }
}
