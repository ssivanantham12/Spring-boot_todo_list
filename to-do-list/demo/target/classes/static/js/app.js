const API_URL = "http://localhost:8088/api/todos";

window.onload = function () {
    loadTodos();
};

function loadTodos() {

    fetch(API_URL)
        .then(response => response.json())
        .then(data => {

            const todoList = document.getElementById("todoList");
            todoList.innerHTML = "";

            data.forEach(todo => {

                todoList.innerHTML += `
                <div class="todo-card">

                    <h3>${todo.title}</h3>

                    <p>${todo.description || ''}</p>

                    <p>Status :
                    ${todo.completed ?
                        '<span style="color:green">Completed</span>'
                        :
                        '<span style="color:red">Pending</span>'}
                    </p>

                    <div class="actions">

                        <button class="complete"
                        onclick="completeTodo(${todo.id},'${todo.title}','${todo.description}')">
                        Complete
                        </button>

                        <button class="delete"
                        onclick="deleteTodo(${todo.id})">
                        Delete
                        </button>

                    </div>

                </div>
                `;
            });
        });
}

function addTodo() {

    const title = document.getElementById("title").value;
    const description = document.getElementById("description").value;

    fetch(API_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            title,
            description,
            completed: false
        })
    })
    .then(() => {
        document.getElementById("title").value = "";
        document.getElementById("description").value = "";
        loadTodos();
    });
}

function deleteTodo(id) {

    fetch(`${API_URL}/${id}`, {
        method: "DELETE"
    })
    .then(() => loadTodos());
}

function completeTodo(id, title, description) {

    fetch(`${API_URL}/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            title: title,
            description: description,
            completed: true
        })
    })
    .then(() => loadTodos());
}