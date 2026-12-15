package com.kdss.portal;
/** Production AI requires an authenticated server proxy. No API key belongs in the APK. */
public class GeminiHelper {
    public interface AIResponseCallback { void onSuccess(String reply); void onError(String error); }
    public boolean isApiKeyConfigured() { return false; }
    public void askAI(String promptText, AIResponseCallback callback) {
        callback.onError("AI service is not connected. A school-authorized server is required; no data was sent.");
    }
}
