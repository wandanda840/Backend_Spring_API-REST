package tpspring.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tools.jackson.databind.ObjectMapper;
import tpspring.model.Todo;


@Service
public class TodoServiceV2 {
    //private long cpt = 0L; //compteur pour générer des IDs uniques pour les nouveaux Todo
    /*private final Map<Long, Todo> todos = new java.util.HashMap<>() //j'initiale une map avec deux objets Todo
            {{
                put(1L, new Todo(1L, "Todo 1"));
                put(2L, new Todo(2L, "Todo 2"));
            }};*/
    
    @Autowired
    private TodoCrudRepository repository;

    @Autowired
    private ObjectMapper objectMapper;


    //Equivalent du POST
    public Todo addTodo(final Todo todo) {
        System.out.println("Processing Todo: ");
        todo.setId(0L);
        repository.save(todo); //génèrer un ID unique pour le nouveau Todo
        return todo;
	}


  // true if newTodo corresponds to an existing todo
    //Equivalent du PUT
	public boolean replaceTodo(final Todo newTodo) {

        if (!repository.existsById(newTodo.getId())) {
            //Retourner un false pour un code 400
            return false;
        }else {
            repository.save(newTodo);
            return true;
        }
	}
// true if id corresponds to an existing todo

    //Equivalent du DELETE
	public boolean removeTodo(final long id) {
        if (!repository.existsById(id)) {
            //Retourner un code 400
            return false;
        }
        repository.deleteById(id);
        System.out.println("Todo list: " + repository.findAll());
        return true;
	}


    //@PATCH
	public Todo modifyTodo(Map<String, Object> partialTodo, long id) {
        if (!repository.existsById(id)) {
            //Retourner un code 400
            return null;
        }
        
        Todo todoFound= repository.findById(id).get();
        
        try {
            //Mise à jour des champs de todoFound avec les nouveaux champs de partialTodo
            objectMapper.updateValue(todoFound, partialTodo);
        } catch (Exception e) {
            e.printStackTrace();
            //Retourner un code 400
            return null;
        }
        System.out.println("Todo list: " + repository.findAll());
        //Retourner un code 200
        repository.save(todoFound);
        return todoFound;
	}

	public Todo findTodo(final long id) {
        System.out.println("######################PROCESSING FIND TODO WITH ID: " + id );
        if (!repository.existsById(id)) {
            return null;
        }
        System.out.println("Todo list found: " + repository.findAll());
		return repository.findById(id).get();
    }

    public List<Todo> findTodoByTitle(final String title) {
        return repository.findByTitle(title);
        
    }

    public List<Todo> findAllTodosByTitle(String title) {
        return repository.findByTitle(title);
    }
    public Iterable<Todo> findAlll(){
        return repository.findAll();
    }
}
