package com.university.notifications.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "push_notifications")
@PrimaryKeyJoinColumn(name = "notification_id")
public class PushNotification extends Notification {

    @Column(nullable = false, length = 180)
    private String deviceToken;

    @Column(nullable = false, length = 120)
    private String title;

    public String getDeviceToken() {
        return deviceToken;
    }

    public void setDeviceToken(String deviceToken) {
        this.deviceToken = deviceToken;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
