package todo.ToDoList.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import todo.ToDoList.models.ToDO;

//CRUD
public interface ToDoRepository extends JpaRepository<ToDO, Long> {

}
