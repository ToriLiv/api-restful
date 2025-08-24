package api_rest.todo_list.repository;
import api_rest.todo_list.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

//TodoRepository interface for performing CRUD operations on Todo entities.

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByUserId(Long userId);
}
