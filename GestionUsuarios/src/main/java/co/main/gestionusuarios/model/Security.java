package co.main.gestionusuarios.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Security {
    @Id
    private Long id;
    private String user_name;
    private String prefered;
    @OneToMany(mappedBy = "security")
    private List<CipherMFA2> cipherMFA2;
    @OneToMany(mappedBy = "security")
    private List<AccessPhone> accessPhone;

}
