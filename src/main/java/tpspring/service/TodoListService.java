package tpspring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tpspring.model.Todo;
import tpspring.model.TodoList;

@Service
public class TodoListService {
    

    @Autowired
    private TodoListCrudRepository repository;

    @Autowired
    private TodoCrudRepository todoRepository;

    //@POST
    //Equivalent du POST
    public TodoList addTodoList(final String nametodolist) {
        System.out.println("Processing AddTodolist: ");
        TodoList todoList = new TodoList();
        todoList.setId(0L);
        todoList.setName(nametodolist);
        repository.save(todoList); //génèrer un ID unique pour le nouveau Todo
        return todoList;
	}


  // true if newTodo corresponds to an existing todo

    //@PUT
    //Equivalent du PUT
	public boolean replaceTodoList(final TodoList newTodoList) {

        if (!repository.existsById(newTodoList.getId())) {
            //Retourner un false pour un code 400
            return false;
        }else {
            repository.save(newTodoList);
            return true;
        }
	}


// true if id corresponds to an existing todo

    //@DELETE
    //Equivalent du DELETE
	public boolean removeTodoList(final long id) {
        if (!repository.existsById(id)) {
            //Retourner un code 400
            return false;
        }
        repository.deleteById(id);
        System.out.println("Todo list: " + repository.findAll());
        return true;
	}



    // @PATCH
    //Equivalent du PATCH
	public TodoList modifyTodoList(final TodoList partialTodoList) {
        if (!repository.existsById(partialTodoList.getId())) {
            //Retourner un code 400
            return null;
        }
        
        TodoList todoListFound= repository.findById(partialTodoList.getId()).get();

        //On teste la présence de chque attibut

        if(partialTodoList.getName() != null) {
            todoListFound.setName(partialTodoList.getName());
        }

        if(partialTodoList.getTodos() != null) {
            todoListFound.setTodos(partialTodoList.getTodos());
        }

        if(partialTodoList.getOwner() != null) {
            todoListFound.setOwner(partialTodoList.getOwner());
        }



        //System.out.println("Todo list: " + repository.findAll());

        //Retourner un code 200
        repository.save(todoListFound);
        return todoListFound;
	}




	public TodoList findTodoList(final long id) {
        System.out.println("######################PROCESSING FIND TODO WITH ID: " + id );
        if (!repository.existsById(id)) {
            return null;
        }
        //System.out.println("Todo list found: " + repository.findAll());
		return repository.findById(id).get();
    }

    //Méthode pour ajouter une todo à une todolist
    public TodoList addTodoToTodoList(final long idlist, final long idtodo) {
        if (!repository.existsById(idlist)) {
            return null;
        }
        else{
            if (!todoRepository.existsById(idtodo)) {
                return null;
            }else {
                TodoList todoListFound= repository.findById(idlist).get();

                List<Todo> todos = todoListFound.getTodos();
                todos.add(todoRepository.findById(idtodo).get());
                todoListFound.setTodos(todos);
                repository.save(todoListFound);

                return todoListFound;
            }


        }
    }

}
