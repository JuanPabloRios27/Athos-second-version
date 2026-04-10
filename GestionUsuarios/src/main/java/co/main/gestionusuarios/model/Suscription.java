package co.main.gestionusuarios.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Suscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private boolean isAuthor;
    private boolean isPremium;
    private int numberOfReaders;
    private int numberOfAuthors;
    private int numberOfBooks;


}
