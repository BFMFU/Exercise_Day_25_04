package app.product.bt25_04.reponsitory;

import app.product.bt25_04.model.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}
