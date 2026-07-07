package tpspring.controller;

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





@RestController
@RequestMapping("api/v1/public/todo")
@CrossOrigin
public class TodoControllerV1 {

    private final Map<Long, Todo> todos = new java.util.HashMap<>() //j'initiale une map avec deux objets Todo
            /*{{
                put(1L, new Todo(1L, "Todo 1"));
                put(2L, new Todo(2L, "Todo 2"));
            }}*/;
    
    private long cpt = 0L; //compteur pour générer des IDs uniques pour les nouveaux Todo

    @GetMapping(path = "todo/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public Todo todo(@PathVariable("id") String id) {
        if (!todos.containsKey(Long.parseLong(id))) {
            System.out.println("Todo with id " + id + " not found.");
            return null;
        }
		return todos.get(Long.parseLong(id));
	}

    @PostMapping(path = "todo", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE) //On précise dans la méthode POST que le corps de la requête consume du format JSON et que la réponse produit également du format JSON
	public Todo todo(@RequestBody Todo todo) {
        System.out.println("Processing Todo: ");
        todo.setId(++cpt); //génèrer un ID unique pour le nouveau Todo
        todos.put(todo.getId(), todo);
        System.out.println("Todo list: " + todos.values());
        return todo;
	}

    @DeleteMapping(path = "todo/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> deleteTodo(@PathVariable("id") String id) {
        if (!todos.containsKey(Long.parseLong(id))) {
            //Retourner un code 400
            return ResponseEntity.badRequest().build();
        }
        todos.remove(Long.parseLong(id));
        System.out.println("Todo list: " + todos.values());
        return ResponseEntity.ok().build();
    }

    @PutMapping(path = "todo/{id}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> putTodo(@PathVariable String id, @RequestBody Todo entity) {
        if (!todos.containsKey(Long.parseLong(id))) {
            //Retourner un code 400
            return ResponseEntity.badRequest().build();
        }
        todos.put(Long.parseLong(id), entity);
        System.out.println("Todo list: " + todos.values());
        //Retourner un code 200
        return ResponseEntity.ok().build();
    }

    @PatchMapping(path = "todo", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> patchTodo(@RequestBody Todo todo) {
        if (!todos.containsKey(todo.getId())) {
            //Retourner un code 400
            return ResponseEntity.badRequest().build();
        }
        
        Todo todoFound= todos.get(todo.getId());
        if(todo.getDescription() != null) {
            todoFound.setDescription(todo.getDescription());
        }
        if(todo.getTitle() != null) {
            todoFound.setTitle(todo.getTitle());
        }
        if(todo.getCategories() != null) {
            todoFound.setCategories(todo.getCategories());
        }
        System.out.println("Todo list: " + todos.values());
        //Retourner un code 200
        return ResponseEntity.ok().build();
    }
    
	
}
