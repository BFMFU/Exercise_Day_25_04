package app.product.bt25_04.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Content cannot be blank")
    private String content;

    @FutureOrPresent(message = "Due date must be in the present or future")
    private LocalDate dueDate;

    private String status;
    private String priority;
}
