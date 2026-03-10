const url = "http://localhost:8080/livros";

function adicionarLivro() {
    const inputNome = document.getElementById("nomeDoLivro");
    const inputAno = document.getElementById("anoDeLancamento");
    const inputPaginas = document.getElementById("numeroDePaginas");
    const inputAutor = document.getElementById("nomeDoAutor");
    const inputLidas = document.getElementById("numeroDePaginasLidas")

    const numeroDePaginasLidas = inputLidas.value.trim();
    const nomeDoLivro = inputNome.value.trim();
    const anoDeLancamento = inputAno.value.trim();
    const numeroDePaginas = inputPaginas.value.trim();
    const nomeDoAutor = inputAutor.value.trim();

    if (!nomeDoLivro || !anoDeLancamento || !numeroDePaginas || !nomeDoAutor) {
        alert("Preencha todos os campos!");
        return;
    }

    const livro = {
        numeroDePaginasLidas: Number(numeroDePaginasLidas),
        nomeDoLivro: nomeDoLivro,
        anoDeLancamento: Number(anoDeLancamento),
        numeroDePaginas: Number(numeroDePaginas),
        nomeDoAutor: nomeDoAutor,
        ativo: true
    };

    fetch(url, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(livro)
    })
    .then(response => {
        if (!response.ok) throw new Error("Erro ao cadastrar");
        return response.json();
    })
    .then(() => {
        inputNome.value = "";
        inputAno.value = "";
        inputPaginas.value = "";
        inputAutor.value = "";
        inputLidas.value = "";
        listarLivros();
    })
    .catch(error => console.error("Erro:", error));
}

function listarLivros() {
    fetch(url)
    .then(response => response.json())
    .then(livros => {
        const lista = document.getElementById("listaLivros");
        lista.innerHTML = "";

        livros.forEach(livro => {
            const item = document.createElement("li");
            item.innerHTML = `
                 <b>Nome do livro: ${livro.nomeDoLivro}</b> 
                (Ano de lançamento: ${livro.anoDeLancamento})
                Nome do autor: ${livro.nomeDoAutor} 
                Páginas: ${livro.numeroDePaginas} 
                Páginas Lidas: ${livro.numeroDePaginasLidas} 
                <button onclick="deletarLivro(${livro.id})">🗑️</button>
                <button onclick="alterarNumeroDePaginasLidas(${livro.id})">✏️ Atualizar páginas lidas</button>
            `;
            lista.appendChild(item);
        });
    })
    .catch(error => console.error("Erro ao listar:", error));
}


function deletarLivro(id) {
    fetch(`${url}/${id}`, { method: "DELETE" })
    .then(() => listarLivros())
    .catch(error => console.error("Erro ao deletar:", error));
}

function alterarNumeroDePaginasLidas(id) {
    const novasPaginasLidas = prompt("Digite o novo número de páginas lidas:");

    if (novasPaginasLidas === null) return;

    fetch(`${url}/${id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            numeroDePaginasLidas: Number(novasPaginasLidas)
        })
    })
    .then(() => listarLivros())
    .catch(error => console.error("Erro ao alterar:", error));
}

listarLivros();