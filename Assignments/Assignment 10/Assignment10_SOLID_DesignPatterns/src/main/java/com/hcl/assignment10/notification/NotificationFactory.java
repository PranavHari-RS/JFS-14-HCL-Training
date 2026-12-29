package com.hcl.assignment10.notification;

/** Factory centralizes the creation of notification strategy objects. */
public final class NotificationFactory {
    private NotificationFactory() { }

    public static NotificationStrategy create(String channel) {
        if (channel == null) {
            throw new IllegalArgumentException("Notification channel is required.");
        }
        return switch (channel.trim().toUpperCase()) {
            case "EMAIL" -> new EmailNotificationStrategy();
            case "SMS" -> new SmsNotificationStrategy();
            case "PUSH" -> new PushNotificationAdapter(new LegacyPushClient());
            default -> throw new IllegalArgumentException(
                    "Unsupported notification channel: " + channel);
        };
    }
}
