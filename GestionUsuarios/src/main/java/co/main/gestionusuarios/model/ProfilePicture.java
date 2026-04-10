package co.main.gestionusuarios.model;

import jakarta.persistence.*;

@Entity
public class ProfilePicture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String filePictureLocation;
    private byte[] picture;
    private boolean isActive;
    private String firstLetter;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFilePictureLocation() {
        return filePictureLocation;
    }

    public void setFilePictureLocation(String filePictureLocation) {
        this.filePictureLocation = filePictureLocation;
    }

    public byte[] getPicture() {
        return picture;
    }

    public void setPicture(byte[] picture) {
        this.picture = picture;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getFirstLetter() {
        return firstLetter;
    }

    public void setFirstLetter(String firstLetter) {
        this.firstLetter = firstLetter;
    }
}
