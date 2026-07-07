package tpspring.service;

import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.ObjectReader;
import tools.jackson.databind.json.JsonMapper;
import tpspring.model.Category;
import tpspring.model.Todo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


// Defines a configuration for using a fake marshaller (ObjectMapper)
@TestConfiguration
class TestConfigWithFakeMarshaller {
    @Bean
    public ObjectMapper om() {
        var om = Mockito.mock(ObjectMapper.class);
        Mockito.when(om.reader()).thenReturn(Mockito.mock(ObjectReader.class));
        return om;
    }
}

@ExtendWith(SpringExtension.class)
@SpringBootTest
public class TestTodoServiceV2 {
    // Mocking the repository
    @MockitoBean
    private TodoCrudRepository repository;

    @Autowired
    private TodoServiceV2 todoService;

    @Autowired
    ObjectMapper om;

    Todo todo;
    Todo todo2;
    Map<String, Object> map;

    @BeforeEach
    void setUp() {
        // To adapt
        todo = new Todo(1L, "title 1", "bar", List.of(Category.LOW_PRIORITY), null, "foo");
        todo2 = new Todo(2L, "title 2", "foo", List.of(Category.HIGH_PRIORITY), null, "you");
        map = new HashMap<>();
        map.put("title", "foo");
        map.put("description", "bar");
    }

    @Nested
    class WithTrueMarshaller {
         @Test()
         public void addTodoIsOk() {
            // Configuring the mock so that a call to 'save' with 'todo' will return the same todo
            Mockito.when(repository.save(todo)).thenReturn(todo);

            Todo res = todoService.addTodo(todo);

            // Checking that the method returns the result of 'save'.
            // To adapt since not same:
            assertSame(todo, res);
         }

         @Test()
        public void replaceTodoIsOk() {

             Todo todo3 = new Todo(2L, "title 3", "foo", List.of(Category.HIGH_PRIORITY), null, "you");
             

             Mockito.when(repository.existsById(2L)).thenReturn(true);
             Mockito.when(repository.save(todo3)).thenReturn(todo3);

             Boolean state = todoService.replaceTodo(todo3);

             assertSame(true, state);



         }
    }



    @Import(TestConfigWithFakeMarshaller.class)
    @Nested
    class WithFakeMarshaller {
         @Test()
         public void test() {

               // Mockito.when(om.updateValue(todo, map)).thenThrow(JsonMappingException.class);
         }
    }
}
