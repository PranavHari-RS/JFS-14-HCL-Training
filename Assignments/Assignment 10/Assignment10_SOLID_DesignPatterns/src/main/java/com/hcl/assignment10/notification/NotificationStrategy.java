package com.hcl.assignment10.notification;

/** Strategy interface: interchangeable notification algorithms implement this contract. */
public interface NotificationStrategy {
    void send(String recipient, String message);
    String getChannelName();
}
