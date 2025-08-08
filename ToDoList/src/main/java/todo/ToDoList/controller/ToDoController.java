package todo.ToDoList.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import todo.ToDoList.models.ToDO;
import todo.ToDoList.services.ToDoServices;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class ToDoController {

    @Autowired
    private ToDoServices toDoServices;

    @PostMapping("/create")
    public ResponseEntity<?> createUser(@Valid @RequestBody ToDO data) {
        try {
            ToDO todo = toDoServices.createTodo(data);
            if (todo == null) {
                return new ResponseEntity<>("User not created", HttpStatus.BAD_REQUEST);
            }
            return new ResponseEntity<>(todo, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error creating user: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getUser/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) {
        try {
            ToDO todo = toDoServices.getTodo(id);
            if (todo == null) {
                return new ResponseEntity<>("No such user found", HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(todo, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error retrieving user: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getUser")
    public ResponseEntity<?> getUserAll() {
        try {
            List<ToDO> list = toDoServices.getTodoAll();
            if (list.isEmpty()) {
                return new ResponseEntity<>("No users available", HttpStatus.OK);
            }
            return new ResponseEntity<>(list, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error fetching users: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> getUpdate(@RequestBody ToDO data) {
        try {
            Long id = data.getId();
            ToDO existing = toDoServices.getTodo(id);

            if (existing == null) {
                return new ResponseEntity<>("No such user exists to update with ID: " + id, HttpStatus.NOT_FOUND);
            }

            ToDO todo = toDoServices.updateTodo(data);
            if (todo == null) {
                return new ResponseEntity<>("Data not updated", HttpStatus.BAD_REQUEST);
            }

            return new ResponseEntity<>(todo, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error updating user: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        try {
            ToDO existing = toDoServices.getTodo(id);
            if (existing == null) {
                return new ResponseEntity<>("No such user exists with ID: " + id, HttpStatus.NOT_FOUND);
            }

            toDoServices.deleteTodo(id);
            return new ResponseEntity<>("Data deleted successfully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed to delete data: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/paging")
    public ResponseEntity<Page<ToDO>> getPage(@RequestParam int page, @RequestParam int size) {
        return new ResponseEntity<>(toDoServices.pageTodo(page, size), HttpStatus.OK);
    }
}
