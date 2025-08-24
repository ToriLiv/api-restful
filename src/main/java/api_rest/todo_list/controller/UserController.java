package api_rest.todo_list.controller;
import api_rest.todo_list.model.User;
import api_rest.todo_list.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

//--------------Response entity is used to represent the whole HTTP response --------------//
/*
* CONTROLLER: manage HTTP requests and responses, maps URLs to methods,
* handles input validation, and returns appropriate HTTP status codes.
* */
@RestController
@RequestMapping("/api/users")
public class UserController {

        @Autowired
        private UserService userService;

        //--------------------endpoints--------------------//

        //------------get all users------------//
        @GetMapping
        public ResponseEntity<List<User>> list() {
            return ResponseEntity.ok(userService.list());
        }

        //------------get user by id------------//
        @GetMapping("/{id}")
        public ResponseEntity<User> get(@PathVariable Long id) {
            User user = userService.get(id);
            if (user != null) {
                return ResponseEntity.ok(user);
            } else {
                return ResponseEntity.notFound().build();
            }
        }

        //------------create new user------------//
        @PostMapping
        public ResponseEntity<User> create(@RequestBody User user) {
            User savedUser = userService.save(user);
            return ResponseEntity.status(201).body(savedUser);
        }

        //------------update user by id------------//
        @PutMapping("/{id}")
        public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User user){
            User updated = userService.update(id, user);
            if (updated != null){
                return ResponseEntity.ok(updated);
            }else{
                return ResponseEntity.notFound().build();
            }
        }

        //------------delete user by id------------//
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete(@PathVariable Long id) {
            User existingUser = userService.get(id);
            if (existingUser != null) {
                userService.delete(id);
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        }
}
