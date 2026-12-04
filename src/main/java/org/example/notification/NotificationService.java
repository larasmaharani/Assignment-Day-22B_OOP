package org.example.notification;

public class NotificationService {
    public static int processBatch(Notification[] notifications) {
        if (notifications == null) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < notifications.length; i++) {
            if (notifications[i] != null) {
                System.out.println(notifications[i].send());
                count++;
            }
        }
        return count;
    }
}
