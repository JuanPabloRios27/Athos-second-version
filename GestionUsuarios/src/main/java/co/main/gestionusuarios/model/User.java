package co.main.gestionusuarios.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    /**
     * Atributos de la entidad User
     * GeneratedValue permite generar el ID automaticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="user_name", nullable = false, unique = true)
    private String username;
    private String email;
    private String password;
    @Column(name="suscription_type")
    private String suscriptionType;
    /**
     * Relacion con la entidad NameData
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_name_data",  referencedColumnName = "id")
    private NameData nameData;
    /**
     * Relacion con la entidad Suscription
     *
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_contact", referencedColumnName = "id")
    private Contact contact;
    /**
     * Relacion con la entidad suscription.
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_suscription", referencedColumnName = "id")
    private Suscription suscription;
    /**
     * Relacion con la entidad notifications.
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_notifications", referencedColumnName = "id")
    private Notifications notifications;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_profile_picture", referencedColumnName = "id")
    private ProfilePicture profilePicture;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSuscriptionType() {
        return suscriptionType;
    }

    public void setSuscriptionType(String suscriptionType) {
        this.suscriptionType = suscriptionType;
    }

    public NameData getNameData() {
        return nameData;
    }

    public void setNameData(NameData nameData) {
        this.nameData = nameData;
    }

    public Contact getContact() {
        return contact;
    }

    public void setContact(Contact contact) {
        this.contact = contact;
    }

    public Suscription getSuscription() {
        return suscription;
    }

    public void setSuscription(Suscription suscription) {
        this.suscription = suscription;
    }

    public Notifications getNotifications() {
        return notifications;
    }

    public void setNotifications(Notifications notifications) {
        this.notifications = notifications;
    }

    public ProfilePicture getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(ProfilePicture profilePicture) {
        this.profilePicture = profilePicture;
    }
}
