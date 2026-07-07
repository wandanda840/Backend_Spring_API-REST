package tpspring.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tpspring.model.Todo;
import tpspring.service.TodoServiceV2;

@RestController
@RequestMapping("api/v2/private/todo")
@CrossOrigin
public class TodoControllerV2 {
    

    private final TodoServiceV2 todoservice;

    public TodoControllerV2(TodoServiceV2 todoservice) {
        this.todoservice = todoservice;
    }

    @GetMapping(path = "todo/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public Todo todo(@PathVariable("id") String id) {
        return todoservice.findTodo(Long.parseLong(id));

	}

    //Get pour trouver via le titre
    @GetMapping(path = "todo/title/{title}", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Todo> findTodoByTitle(@PathVariable("title") String title) {
        return todoservice.findAllTodosByTitle(title);
    }
    
    @PostMapping(path = "todo", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE) //On précise dans la méthode POST que le corps de la requête consume du format JSON et que la réponse produit également du format JSON
	public Todo todo(@RequestBody Todo todo) {
        return todoservice.addTodo(todo);
	}

    @DeleteMapping(path = "todo/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> deleteTodo(@PathVariable("id") String id) {
        if (!todoservice.removeTodo(Long.parseLong(id))) {
            //Retourner un code 400
            return ResponseEntity.badRequest().build();
        }
        System.out.println("Todo list: " + todoservice.findAlll());
        return ResponseEntity.ok().build();
    }

    @PutMapping(path = "todo", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> putTodo(@RequestBody Todo entity) {
        boolean response = todoservice.replaceTodo(entity);
        if (!response) {
            //Retourner un code 400
            return ResponseEntity.badRequest().build();
        }else {
            //Retourner un code 200
            return ResponseEntity.ok().build();
        }
    }

    @PatchMapping(path = "todo/{id}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> patchTodo(@RequestBody Map<String, Object> partialTodo, @PathVariable("id") long id) {
        if (todoservice.modifyTodo(partialTodo, id) == null) {
            //Retourner un code 400
            return ResponseEntity.badRequest().build();
        }else {
            //Retourner un code 200
            return ResponseEntity.ok().build();
        }
    }

    

    }
