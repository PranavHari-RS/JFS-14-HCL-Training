package com.hcl.assignment10.notification;

public class SmsNotificationStrategy implements NotificationStrategy {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[SMS] To: " + recipient + " | Message: " + message);
    }

    @Override
    public String getChannelName() {
        return "SMS";
    }
}
