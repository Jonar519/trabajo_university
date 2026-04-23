package com.university.notifications.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "email_notifications")
@PrimaryKeyJoinColumn(name = "notification_id")
public class EmailNotification extends Notification {

    @Column(nullable = false, length = 120)
    private String emailAddress;

    @Column(nullable = false, length = 120)
    private String subject;

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
