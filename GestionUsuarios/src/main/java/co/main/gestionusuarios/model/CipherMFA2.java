package co.main.gestionusuarios.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class CipherMFA2 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codeMessage;
    private boolean isSuccessful;
    private Date dateSent;
    private String confirmEmail;
    @ManyToOne
    @JoinColumn(name = "id_security")
    private Security security;
}
