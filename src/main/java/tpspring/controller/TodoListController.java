package tpspring.controller;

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

import tpspring.model.TodoList;
import tpspring.service.TodoListService;

@RestController
@RequestMapping("api/v2/private/todolist")
@CrossOrigin
public class TodoListController {
    
    private final TodoListService todolistservice;

    public TodoListController(TodoListService todolistservice) {
        this.todolistservice = todolistservice;
    }


    @GetMapping(path = "todolist/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public TodoList getTodoList(@PathVariable("id") String id) {
        
        return todolistservice.findTodoList(Long.parseLong(id));

	}

    @PostMapping(path = "todolist", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE) //On précise dans la méthode POST que le corps de la requête consume du format JSON et que la réponse produit également du format JSON
	public TodoList addTodoList(@RequestBody String nametodoList) {
        //return todolistservice.addTodoList(todoList);

        //On va utiliser le NamedDTO pour n'exposer que le nom et la description de la TodoList


        return todolistservice.addTodoList(nametodoList);
        
	}

    @DeleteMapping(path = "todolist/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> deleteTodoList(@PathVariable("id") String id) {
        if (!todolistservice.removeTodoList(Long.parseLong(id))) {
            //Retourner un code 400
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok().build();
    }

    @PutMapping(path = "todolist", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> putTodoList(@RequestBody TodoList todoList) {
        boolean response = todolistservice.replaceTodoList(todoList);
        if (!response) {
            //Retourner un code 400
            return ResponseEntity.badRequest().build();
        }else {
            //Retourner un code 200
            return ResponseEntity.ok().build();
        }
    }

    @PatchMapping(path = "todolist", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> patchTodoList(@RequestBody TodoList todoList) {
        if (todolistservice.modifyTodoList(todoList) == null) {
            //Retourner un code 400
            return ResponseEntity.badRequest().build();
        }else {
            //Retourner un code 200
            return ResponseEntity.ok().build();
        }
    }

    @PatchMapping(path = "todolist/addatodo/{idlist}/{idtodo}", produces = MediaType.APPLICATION_JSON_VALUE)
        public ResponseEntity<Void> patchAddTodoToTodoList(@PathVariable("idlist") String idlist, @PathVariable("idtodo") String idtodo) {
            TodoList response = todolistservice.addTodoToTodoList(Long.parseLong(idlist), Long.parseLong(idtodo));
            if (response == null) {
                //Retourner un code 400
                return ResponseEntity.badRequest().build();
            }else {
                //Retourner un code 200
                System.out.println("##################################### TO DO AJOUTE AVEC SUCCES #####################################");
                System.out.println("Todo list after adding todo: " + response);
                return ResponseEntity.ok().build();
            }
    }
}
