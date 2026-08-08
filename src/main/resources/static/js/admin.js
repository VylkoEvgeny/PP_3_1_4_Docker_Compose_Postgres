function loadUsers() {
    fetch('/api/admin/users')
        .then(response => response.json())
        .then(users => {
            let table = document.getElementById("usersTable");
            table.innerHTML = "";
            users.forEach(user => {
                let roles = user.roles
                    .map(role => role.roleName.replace("ROLE_", ""))
                    .join(", ");
                let row = `
                <tr>
                    <td>${user.id}</td>
                    <td>${user.firstName}</td>
                    <td>${user.lastName}</td>
                    <td>${user.age}</td>
                    <td>${user.email}</td>
                    <td>${roles}</td>
                    
                    <td>
                        <button class="btn btn-sm btn-info"
                                onclick="getUser(${user.id})"
                                data-bs-toggle="modal"
                                data-bs-target="#editModal">
                            Edit
                        </button>
                    </td>

                    <td>
                        <button class="btn btn-sm btn-danger"
                                onclick="getUserForDelete(${user.id})"
                                data-bs-toggle="modal"
                                data-bs-target="#deleteModal">
                            Delete
                        </button>
                    </td>
                </tr>`;
                table.innerHTML += row;
            });
        });
}

function getUser(id) {
    fetch('/api/admin/users/' + id)
        .then(response => response.json())
        .then(user => {
            document.getElementById("id").value = user.id;
            document.getElementById("firstName").value = user.firstName;
            document.getElementById("lastName").value = user.lastName;
            document.getElementById("age").value = user.age;
            document.getElementById("email").value = user.email;
            loadRoles(user);
        })
}

function loadRoles(user) {
    fetch('/api/admin/roles')
        .then(response => response.json())
        .then(roles => {
            let select = document.getElementById("roles");
            select.innerHTML = "";

            roles.forEach(role => {

                let selected = user.roles.some(userRole => userRole.id === role.id);

                let option = `
                    <option value="${role.id}" ${selected ? "selected" : ""}>
                        ${role.roleName.replace("ROLE_", "")}
                    </option>
                `;

                select.innerHTML += option;
            });

        });
}
document.getElementById("editForm").addEventListener("submit", function (event) {
    event.preventDefault();

    let form = event.target;

    let roleIds = Array.from(
        document.getElementById("roles").selectedOptions
    ).map(option => Number(option.value));

    let user = {
        firstName: form.firstName.value,
        lastName: form.lastName.value,
        age: Number(form.age.value),
        email: form.email.value,
        password: form.password.value,
        roleIds: roleIds
    };

    fetch(`/api/admin/users/${form.id.value}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(user)
    })
        .then(response => {
            if (!response.ok) {
                throw new Error("Ошибка при обновлении пользователя");
            }
            return response.json();
        })
        .then(user => {
            console.log("Пользователь обновлен:", user);

            loadUsers();

            bootstrap.Modal
                .getInstance(document.getElementById("editModal"))
                .hide();
        })
        .catch(error => {
            console.error(error);
        });
});

function getUserForDelete(id) {

    fetch('/api/admin/users/' + id)
        .then(response => response.json())
        .then(user => {

            document.getElementById("deleteId").value = user.id;

            document.getElementById("deleteFirstName").value = user.firstName;
            document.getElementById("deleteLastName").value = user.lastName;
            document.getElementById("deleteAge").value = user.age;
            document.getElementById("deleteEmail").value = user.email;

            loadDeleteRoles(user);
        });
}

function loadDeleteRoles(user) {

    fetch('/api/admin/roles')
        .then(response => response.json())
        .then(roles => {

            let select = document.getElementById("deleteRoles");

            select.innerHTML = "";

            roles.forEach(role => {

                let selected = user.roles.some(
                    userRole => userRole.id === role.id
                );

                let option = `
                    <option value="${role.id}" ${selected ? "selected" : ""}>
                        ${role.roleName.replace("ROLE_", "")}
                    </option>
                `;

                select.innerHTML += option;
            });
        });
}

document.getElementById("deleteForm")
    .addEventListener("submit", function(event) {

        event.preventDefault();

        let id = document.getElementById("deleteId").value;


        fetch('/api/admin/users/' + id, {
            method: "DELETE"
        })
            .then(response => {

                if (!response.ok) {
                    throw new Error("Ошибка удаления");
                }

                loadUsers();

                bootstrap.Modal
                    .getInstance(
                        document.getElementById("deleteModal")
                    )
                    .hide();
            })
            .catch(error => {
                console.error(error);
            });

    });
function showCreateForm() {

    document.getElementById("usersTableContainer").style.display = "none";

    let container = document.getElementById("createUserContainer");

    container.style.display = "block";

    container.innerHTML = `
        <div class="card">

            <div class="card-header">
                <h5 class="mb-0">New User</h5>
            </div>

            <div class="card-body">

                <form id="createForm">

                    <div class="mb-3">
                        <label class="form-label">
                            First Name
                        </label>
                        <input class="form-control"
                               name="firstName">
                    </div>

                    <div class="mb-3">
                        <label class="form-label">
                            Last Name
                        </label>
                        <input class="form-control"
                               name="lastName">
                    </div>

                    <div class="mb-3">
                        <label class="form-label">
                            Age
                        </label>
                        <input class="form-control"
                               type="number"
                               name="age">
                    </div>

                    <div class="mb-3">
                        <label class="form-label">
                            Email
                        </label>
                        <input class="form-control"
                               name="email">
                    </div>

                    <div class="mb-3">
                        <label class="form-label">
                            Password
                        </label>
                        <input class="form-control"
                               type="password"
                               name="password">
                    </div>

                    <div class="mb-3">
                        <label class="form-label">
                            Role
                        </label>

                        <select class="form-select"
                                id="createRoles"
                                multiple
                                size="2">
                        </select>

                        <div class="form-text">
                            Зажмите Ctrl, чтобы выбрать несколько ролей.
                        </div>
                    </div>

                    <button type="submit"
                            class="btn btn-success">
                        Create
                    </button>

                    <button type="button"
                            class="btn btn-secondary"
                            onclick="showUsersTable()">
                        Cancel
                    </button>

                </form>

            </div>

        </div>
    `;

    loadCreateRoles();
}

function showUsersTable() {

    document.getElementById("createUserContainer").style.display = "none";

    document.getElementById("usersTableContainer").style.display = "block";
}

function loadCreateRoles() {

    fetch('/api/admin/roles')
        .then(response => response.json())
        .then(roles => {

            let select = document.getElementById("createRoles");

            roles.forEach(role => {

                let option = `
                    <option value="${role.id}">
                        ${role.roleName.replace("ROLE_", "")}
                    </option>
                `;

                select.innerHTML += option;
            });
        });
}

document.addEventListener("submit", function(event) {

    if (event.target.id !== "createForm") {
        return;
    }

    event.preventDefault();

    let form = event.target;

    let roleIds = Array.from(
        document.getElementById("createRoles").selectedOptions
    ).map(option => Number(option.value));

    let user = {
        firstName: form.firstName.value,
        lastName: form.lastName.value,
        age: Number(form.age.value),
        email: form.email.value,
        password: form.password.value,
        roleIds: roleIds
    };

    fetch('/api/admin/users', {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(user)
    })
        .then(response => {

            if (!response.ok) {
                throw new Error("Ошибка создания пользователя");
            }

            return response.json();
        })
        .then(user => {

            console.log("Пользователь создан:", user);

            showUsersTable();
            loadUsers();
        })
        .catch(error => {
            console.error(error);
        });
});

loadUsers();

