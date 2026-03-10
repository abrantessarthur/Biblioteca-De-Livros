const url = "http://localhost:8080/pessoa";

function adicionarPessoa() {
    const inputNomePessoa = document.getElementById("nome");
    const inputEmail = document.getElementById("email");
    const inputSenha = document.getElementById("senha");
    const inputNascimento = document.getElementById("dataDeNascimento");
    const inputCpf = document.getElementById("cpf");

    const nome = inputNomePessoa.value.trim();
    const email = inputEmail.value.trim();
    const senha = inputSenha.value.trim();
    const dataDeNascimento = inputNascimento.value.trim();
    const cpf = inputCpf.value.trim();



    const pessoa = {
        nome: nome,
        email: email,
        senha: senha,
        dataDeNascimento: Number(dataDeNascimento),
        cpf: Number(cpf),
        ativo: true
    };

        fetch(url, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(pessoa)
    })
    .then(response => {
        if (!response.ok) throw new Error("Erro ao cadastrar");
        return response.json();
    })
    .then(() => {
        inputNomePessoa.value = "";
        inputEmail.value = "";
        inputSenha.value = "";
        inputNascimento.value = "";
        inputCpf.value = "";
    })
    .catch(error => console.error("Erro:", error));
}
