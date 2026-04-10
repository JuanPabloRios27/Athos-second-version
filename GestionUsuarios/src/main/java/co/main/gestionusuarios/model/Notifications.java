package co.main.gestionusuarios.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Notifications {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private boolean email_notifications;
    private boolean sms_notifications;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public boolean isEmail_notifications() {
        return email_notifications;
    }

    public void setEmail_notifications(boolean email_notifications) {
        this.email_notifications = email_notifications;
    }

    public boolean isSms_notifications() {
        return sms_notifications;
    }

    public void setSms_notifications(boolean sms_notifications) {
        this.sms_notifications = sms_notifications;
    }
}
