package co.main.gestionusuarios.model;

import jakarta.persistence.*;

@Entity
public class AccessPhone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String code_number;
    private String phone_number;
    @ManyToOne
    @JoinColumn(name = "id_security")
    private Security security;
}
