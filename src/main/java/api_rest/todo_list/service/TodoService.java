package api_rest.todo_list.service;
import api_rest.todo_list.model.Todo;
import api_rest.todo_list.model.User;
import api_rest.todo_list.repository.TodoRepository;
import api_rest.todo_list.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * ---------------------SERVICE---------------------
 * Service class for managing Todo entities.
 * This class provides methods to perform CRUD operations on Todo objects.
 * It interacts with the TodoReporisity to access the database.
 */

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Todo> list(){
        return todoRepository.findAll();
    }

    public Todo get(Long id){
        return todoRepository.findById(id).orElse(null);
    }

    public Todo save(Todo todo) {
        if (todo.getUser() == null || todo.getUser().getId() == null) {
            throw new IllegalArgumentException("User ID must be provided");
        }
        User user = userRepository.findById(todo.getUser().getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        todo.setUser(user); //-------->assign the user to the todo
        return todoRepository.save(todo);
    }

    public Todo update(Long id, Todo todo){
        Todo existingTodo = todoRepository.findById(id).orElse(null);
        if (existingTodo != null){
            existingTodo.setTitle(todo.getTitle());
            existingTodo.setDescription(todo.getDescription());
            existingTodo.setCompleted(todo.isCompleted());
            return todoRepository.save(existingTodo);
        }else {
            return null;
        }
    }

    public void delete(Long id){
        todoRepository.deleteById(id);
    }
}
