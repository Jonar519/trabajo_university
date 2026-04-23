CREATE TABLE notifications (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    recipient VARCHAR(120) NOT NULL,
    message VARCHAR(500) NOT NULL,
    sent_at TIMESTAMP,
    status VARCHAR(20) NOT NULL,
    channel VARCHAR(20) NOT NULL,
    type VARCHAR(40) NOT NULL,
    channel_discriminator VARCHAR(31)
);

CREATE TABLE email_notifications (
    notification_id BIGINT PRIMARY KEY,
    email_address VARCHAR(120) NOT NULL,
    subject VARCHAR(120) NOT NULL,
    CONSTRAINT fk_email_notification
        FOREIGN KEY (notification_id) REFERENCES notifications(id)
);

CREATE TABLE sms_notifications (
    notification_id BIGINT PRIMARY KEY,
    phone_number VARCHAR(30) NOT NULL,
    CONSTRAINT fk_sms_notification
        FOREIGN KEY (notification_id) REFERENCES notifications(id)
);

CREATE TABLE push_notifications (
    notification_id BIGINT PRIMARY KEY,
    device_token VARCHAR(180) NOT NULL,
    title VARCHAR(120) NOT NULL,
    CONSTRAINT fk_push_notification
        FOREIGN KEY (notification_id) REFERENCES notifications(id)
);

CREATE INDEX idx_notifications_status ON notifications(status);
CREATE INDEX idx_notifications_channel ON notifications(channel);
CREATE INDEX idx_notifications_type ON notifications(type);
