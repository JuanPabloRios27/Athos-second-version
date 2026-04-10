package co.main.gestionusuarios.repository;

import co.main.gestionusuarios.model.Notifications;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationsRepository extends JpaRepository<Notifications,Long> {
}
