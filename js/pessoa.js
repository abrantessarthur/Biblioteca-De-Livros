const urlPessoas = "http://localhost:8080/pessoas";

function adicionarPessoa() {
    const login = document.getElementById("login").value.trim();
    const senha = document.getElementById("senha").value.trim();

    if (!login || !senha) { alert("Preencha login e senha!"); return; }

    fetch(urlPessoas, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ login, senha })
    })
    .then(response => {
        if (response.status === 409 || !response.ok) {
            throw new Error("Esse email já está cadastrado. Faça login.");
        }
        
        return login_usuario(login, senha);
    })
    .catch(error => alert(error.message));
}

function fazerLogin() {
    const login = document.getElementById("loginEntrada").value.trim();
    const senha = document.getElementById("senhaEntrada").value.trim();

    if (!login || !senha) { alert("Preencha login e senha!"); return; }

    login_usuario(login, senha)
        .catch(error => alert(error.message));
}

function login_usuario(login, senha) {
    return fetch(urlPessoas + "/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ login, senha })
    })
    .then(response => {
        if (!response.ok) throw new Error("Login ou senha inválidos");
        return response.json();
    })
    .then(data => {
        localStorage.setItem("token", data.token);
        window.location.href = "index.html";
    });
}