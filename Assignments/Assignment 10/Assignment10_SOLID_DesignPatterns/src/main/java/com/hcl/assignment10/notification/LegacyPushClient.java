package com.hcl.assignment10.notification;

/** Simulates a third-party API with a different method signature. */
public class LegacyPushClient {
    public void dispatchPush(String destination, String content) {
        System.out.println("[THIRD-PARTY PUSH] Destination: " + destination
                + " | Content: " + content);
    }
}
