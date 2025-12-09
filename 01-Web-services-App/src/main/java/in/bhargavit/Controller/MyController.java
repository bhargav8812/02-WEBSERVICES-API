package in.bhargavit.Controller;

import in.bhargavit.entity.User;
import in.bhargavit.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MyController {
    @Autowired
    private UserService userService;

    @PostMapping("/user")
    public User addUser(@RequestBody User user){
        return userService.createUser(user);
    }
    @GetMapping("/user")
    public List<User> getAllUSerdyls(){
        return userService.getAllUser();
    }
    @GetMapping("/user/{id}")
    public ResponseEntity getUserDtls(@PathVariable Integer id){
        User user = userService.getUserDtls(id).orElse(null);
        if (user!=null){
            return ResponseEntity.ok().body(user);
        }else {
            return ResponseEntity.notFound().build();
        }

    }
    @PutMapping("/user/{id}")
    public ResponseEntity<User>updateUserDtls(@PathVariable Integer id,@RequestBody User user){
        User updated = userService.updateUserDtls(id, user);
        if (updated!=null){
            return ResponseEntity.ok(updated);
        }else {
            return ResponseEntity.notFound().build();
        }
    }
}
