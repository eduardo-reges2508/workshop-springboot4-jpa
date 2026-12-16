package cursoweb.curso.resources;

import cursoweb.curso.entities.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/users")
public class UserResource {

    @GetMapping
    public ResponseEntity<User> findAll(){
        User u = new User(1L, "edu", "dudu@gmail.com", "88940028922", "lerimdudu");
        return ResponseEntity.ok().body(u);
    }
}
