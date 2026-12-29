package com.hcl.assignment10.notification;

/** Adapter makes the third-party push client compatible with NotificationStrategy. */
public class PushNotificationAdapter implements NotificationStrategy {
    private final LegacyPushClient legacyPushClient;

    public PushNotificationAdapter(LegacyPushClient legacyPushClient) {
        this.legacyPushClient = legacyPushClient;
    }

    @Override
    public void send(String recipient, String message) {
        legacyPushClient.dispatchPush(recipient, message);
    }

    @Override
    public String getChannelName() {
        return "PUSH";
    }
}
