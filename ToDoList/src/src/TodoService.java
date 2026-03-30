package src;
import com.example.todo.model.Todo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TodoService {

    private final List<Todo> todoList = new ArrayList<>();

    // CREATE
    public Todo addTodo(Todo todo) {
        todoList.add(todo);
        return todo;
    }

    // READ ALL
    public List<Todo> getAllTodos() {
        return todoList;
    }

    // READ BY ID
    public Todo getTodoById(int id) {
        return todoList.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // UPDATE
    public Todo updateTodo(int id, Todo updatedTodo) {
        for (Todo todo : todoList) {
            if (todo.getId() == id) {
                todo.setTitle(updatedTodo.getTitle());
                todo.setDescription(updatedTodo.getDescription());
                todo.setStatus(updatedTodo.isStatus());
                return todo;
            }
        }
        return null;
    }

    // DELETE
    public String deleteTodo(int id) {
        boolean removed = todoList.removeIf(t -> t.getId() == id);
        return removed ? "Deleted successfully" : "Todo not found";
    }
}