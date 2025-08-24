package api_rest.todo_list.service;
import api_rest.todo_list.model.User;
import api_rest.todo_list.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * ---------------------SERVICE---------------------
 * Service class for managing User entities.
 * This class provides methods to perform CRUD operations on User objects.
 * It interacts with the UserRepository to access the database.
 */
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> list(){
        return userRepository.findAll();
    }

    public User get(Long id){
        return userRepository.findById(id).orElse(null);
    }

    public User save(User user){
        return userRepository.save(user);
    }

    public User update(Long id, User user){
        User existingUser = userRepository.findById(id).orElse(null);
        if (existingUser != null){
            existingUser.setUsername(user.getUsername());
            existingUser.setPassword(user.getPassword());
            return userRepository.save(existingUser);
        }else {
            return null;
        }
    }

    public void delete(Long id){
        userRepository.deleteById(id);
    }
}
