package co.main.gestionusuarios.repository;

import co.main.gestionusuarios.model.Security;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SecurityRepository extends JpaRepository<Security,Long> {
}
