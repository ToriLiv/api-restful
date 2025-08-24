package api_rest.todo_list.repository;
import api_rest.todo_list.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

//UserRepository interface for performing CRUD operations on User entities.

public interface UserRepository extends JpaRepository<User, Long> {
}
