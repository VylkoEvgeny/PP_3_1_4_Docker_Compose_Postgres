fetch('/api/user/current')
    .then(response => response.json())
    .then(user => {

        let table = document.getElementById("userTable");

        let roles = user.roles
            .map(role => role.roleName.replace("ROLE_", ""))
            .join(", ");

        table.innerHTML = `
            <tr>
                <td>${user.id}</td>
                <td>${user.firstName}</td>
                <td>${user.lastName}</td>
                <td>${user.age}</td>
                <td>${user.email}</td>
                <td>${roles}</td>
            </tr>
        `;
    });