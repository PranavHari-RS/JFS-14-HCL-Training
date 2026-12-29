package com.hcl.assignment10.notification;

public class EmailNotificationStrategy implements NotificationStrategy {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[EMAIL] To: " + recipient + " | Message: " + message);
    }

    @Override
    public String getChannelName() {
        return "EMAIL";
    }
}
