package co.main.gestionusuarios.repository;

import co.main.gestionusuarios.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<User, Long> {
    User findByUsername(String userName);

    User findByUsernameAndPassword(String username, String password);
}
