package todo.ToDoList.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
public class ToDO {
    @Id
    @GeneratedValue
    Long id;
    @NotNull
    @NotBlank(message = "Title cannot be blank")
    String a_task;
    @NotNull
    @NotBlank(message = "Description cannot be blank")
    String b_description;
    Boolean c_isCompleted;

    public Long getId() {
        return id;
    }
}
