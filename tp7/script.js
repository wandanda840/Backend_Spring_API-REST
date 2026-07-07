
function getHelloWorld() {
  const apiURL = 'http://localhost:8080/api/v1/public/hello/helloworld';
  const xhr = new XMLHttpRequest();

  xhr.addEventListener("loadend", evt => {
	  if(evt.target.readyState === 4) {
	    console.log('Query 1 executed with success');
	    console.log(evt.target.responseText);

	    const helloTag = document.getElementById("hello");
	    helloTag.innerHTML = evt.target.responseText;
	}
  });

  xhr.open("GET", apiURL); 
  xhr.send();
}

function getTodo(id){
  const apiURL = `http://localhost:8080/api/v2/public/todo/todo/${id}`;
  const xhr = new XMLHttpRequest();

  xhr.addEventListener("loadend", evt => {
	  if(evt.target.readyState === 4) {
	    console.log('Query 1 executed with success');
	    console.log(evt.target.responseText);

      todo= JSON.parse(evt.target.responseText);

      // Ensuite on peut atteindre todo.id, todo.description, ...


	    const helloTag = document.getElementById("todo");
	    helloTag.innerHTML = `Todo ${todo.id} : ${todo.description}`;
	}
  });

  xhr.open("GET", apiURL); 
  xhr.send();
}

getHelloWorld();
getTodo(1);