package co.main.gestionusuarios.repository;

import co.main.gestionusuarios.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact,Long> {
}
