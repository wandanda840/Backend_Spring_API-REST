package tpspring.service;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import tpspring.model.Todo;

@Repository
public interface TodoCrudRepository extends CrudRepository<Todo, Long>{
    @Query("select t from Todo t where t.title = ?1")
    List<Todo> findByTitle(final String title);
}
