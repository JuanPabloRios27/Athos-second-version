package co.main.gestionusuarios.controller;

import co.main.gestionusuarios.model.User;
import co.main.gestionusuarios.repository.UsersRepository;
import co.main.gestionusuarios.service.Cifrado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/users")
@Tag(name = "UserController", description = "is responsible for managing users")
public class UserController {
    @Autowired
    private UsersRepository usersRepository;

    @GetMapping("/list")
    public List<User> getAllUsers() {
        return usersRepository.findAll();
    }
    @GetMapping("/find/{username}/{password}")
    public User getUserByUsername(@PathVariable String username, @PathVariable String password){
        try{
            String passworddes = Cifrado.cifrar(password);
            return usersRepository.findByUsernameAndPassword(username,passworddes);
        }catch(Exception e){
            e.printStackTrace();
            return usersRepository.findByUsername(username);
        }
    }
    @GetMapping("/{id}")
    public User getUserById(Long id) {
        return usersRepository.findById(id).orElse(null);
    }

    @PostMapping("/create")
    public User createUser(@RequestBody User user) {
        String password = user.getPassword();
        try{
            password = Cifrado.cifrar(password);
        } catch(Exception e){
            e.printStackTrace();
        }
        user.setPassword(password);
        return usersRepository.save(user);
    }

    /**
     * Update user
     * @param id
     * @param user
     * @return
     */
    @PutMapping("/update/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return usersRepository.save(user);
    }

    /**
     * Delete user
     */
    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable Long id) {
        usersRepository.deleteById(id);
    }
}
