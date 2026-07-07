package tpspring.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import tpspring.model.Todo;


@Service
public class TodoServiceV1 {
    private long cpt = 0L; //compteur pour générer des IDs uniques pour les nouveaux Todo
    private final Map<Long, Todo> todos = new java.util.HashMap<>() //j'initiale une map avec deux objets Todo
            {{
                put(1L, new Todo(1L, "Todo 1"));
                put(2L, new Todo(2L, "Todo 2"));
            }};

    public Todo addTodo(final Todo todo) {
        System.out.println("Processing Todo: ");
        todo.setId(++cpt); //génèrer un ID unique pour le nouveau Todo
        todos.put(todo.getId(), todo);
        System.out.println("Todo list: " + todos.values());
        return todo;

	}


  // true if newTodo corresponds to an existing todo
    //Equivalent du PUT
	public boolean replaceTodo(final Todo newTodo) {
        if (!todos.containsKey(newTodo.getId())) {
            //Retourner un false pour un code 400
            return false;
        }
        todos.put(newTodo.getId(), newTodo);
        System.out.println("Todo list: " + todos.values());
        //Retourner un true pour un code 200
        return true;
	}
// true if id corresponds to an existing todo

    //Equivalent du DELETE
	public boolean removeTodo(final long id) {
        if (!todos.containsKey(id)) {
            //Retourner un code 400
            return false;
        }
        todos.remove(id);
        System.out.println("Todo list: " + todos.values());
        return true;
	}


    //Equivalent du PATCH
	public Todo modifyTodo(final Todo partialTodo) {
        if (!todos.containsKey(partialTodo.getId())) {
            //Retourner un code 400
            return null;
        }
        
        Todo todoFound= todos.get(partialTodo.getId());
        if(partialTodo.getDescription() != null) {
            todoFound.setDescription(partialTodo.getDescription());
        }
        if(partialTodo.getTitle() != null) {
            todoFound.setTitle(partialTodo.getTitle());
        }
        if(partialTodo.getCategories() != null) {
            todoFound.setCategories(partialTodo.getCategories());
        }
        System.out.println("Todo list: " + todos.values());
        //Retourner un code 200
        return todoFound;
	}

	public Todo findTodo(final long id) {
        System.out.println("######################PROCESSING FIND TODO WITH ID: " + id );
        if (!todos.containsKey(id)) {
            return null;
        }
        System.out.println("Todo list found: " + todos.values());
		return todos.get(id);
    }
}
