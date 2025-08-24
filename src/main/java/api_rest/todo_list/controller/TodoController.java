package api_rest.todo_list.controller;
import api_rest.todo_list.model.Todo;
import api_rest.todo_list.service.TodoService;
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
@RequestMapping("/api/todos") //http://localhost:8080/api/todos
public class TodoController {

    @Autowired
    private TodoService todoService;

    //--------------------endpoints--------------------//

    //------------get all todos------------//
    @GetMapping
    public ResponseEntity<List<Todo>> list() {
        return ResponseEntity.ok(todoService.list());
    }

    //------------get todo by id------------//
    @GetMapping("/{id}")
    public ResponseEntity<Todo> get(@PathVariable Long id) {
        Todo todo = todoService.get(id);
        if (todo != null) {
            return ResponseEntity.ok(todo);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    //------------create new todo------------//
    @PostMapping
    public ResponseEntity<Todo> create(@RequestBody Todo todo) {
        Todo savedTodo = todoService.save(todo);
        return ResponseEntity.status(201).body(savedTodo);
    }

    //------------update todo by id------------//
    @PutMapping("/{id}")
    public ResponseEntity<Todo> update(@PathVariable Long id, @RequestBody Todo todo){
        Todo updated = todoService.update(id, todo);
        if (updated != null){
            return ResponseEntity.ok(updated);
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    //------------delete todo by id------------//
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Todo existingTodo = todoService.get(id);
        if (existingTodo != null) {
            todoService.delete(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
