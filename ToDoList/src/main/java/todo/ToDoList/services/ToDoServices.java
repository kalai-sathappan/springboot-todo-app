package todo.ToDoList.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import todo.ToDoList.models.ToDO;
import todo.ToDoList.repository.ToDoRepository;

import java.util.List;

@Service
public class ToDoServices {
    @Autowired
    private ToDoRepository toDoRepository;

    public ToDO createTodo(ToDO todo){
        return toDoRepository.save(todo);
    }

    public ToDO getTodo(Long id){
        return toDoRepository.findById(id).orElse(null);
    }

    public List<ToDO> getTodoAll(){
        return toDoRepository.findAll();
    }

    public ToDO updateTodo(ToDO todo){
        return toDoRepository.save(todo);
    }

    public void deleteTodo(Long id){
        toDoRepository.deleteById(id);
    }

    public Page<ToDO> pageTodo(int page , int size){
        Pageable paging = PageRequest.of(page, size);
        return toDoRepository.findAll(paging);
    }


}
