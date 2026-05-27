package com.library.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void notifyAdmin(String message) {
        // For now, just log / simulate notification
        System.out.println("ADMIN NOTIFICATION: " + message);
    }
}
