const url = "http://localhost:8080/livros";

function getToken() {
    return localStorage.getItem("token");
}

function authHeaders() {
    return {
        "Content-Type": "application/json",
        "Authorization": "Bearer " + getToken()
    };
}

function adicionarLivro() {
    const inputNome        = document.getElementById("nomeDoLivro");
    const inputAno         = document.getElementById("anoDeLancamento");
    const inputPaginas     = document.getElementById("numeroDePaginas");
    const inputAutor       = document.getElementById("nomeDoAutor");
    const inputLidas       = document.getElementById("numeroDePaginasLidas");
    const inputTipoDeLivro = document.getElementById("tipoDeLivro");

    const nome        = inputNome.value.trim();
    const ano         = inputAno.value.trim();
    const paginas     = Number(inputPaginas.value.trim());
    const autor       = inputAutor.value.trim();
    const paginasLidas = Number(inputLidas.value.trim());
    const tipoDeLivro = inputTipoDeLivro.value.trim();

    if (!nome || !ano || paginas <= 0 || !autor) {
        alert("Preencha todos os campos!");
        return;
    }

    if (paginasLidas > paginas) {
        alert(`Páginas lidas (${paginasLidas}) não podem ser maiores que o total (${paginas})!`);
        return;
    }

    if (ano > 2026 || ano <= 1000) {
        alert("Ano de lançamento não pode ser maior que 2026 e nem menor que 1000");
        return;
    }

    const livro = {
        numeroDePaginasLidas: paginasLidas,
        nomeDoLivro: nome,
        anoDeLancamento: Number(ano),
        numeroDePaginas: paginas,
        nomeDoAutor: autor,
        tipoDeLivro: tipoDeLivro,
        ativo: true
    };

    fetch(url, {
        method: "POST",
        headers: authHeaders(), 
        body: JSON.stringify(livro)
    })
    .then(response => {
        if (!response.ok) return response.text().then(msg => { throw new Error(msg); });
        return response.json();
    })
    .then(() => {
        inputNome.value = "";
        inputAno.value = "";
        inputPaginas.value = "";
        inputAutor.value = "";
        inputLidas.value = "";
        inputTipoDeLivro.value = "";
        listarLivros();
    })
    .catch(error => alert("Erro: " + error.message));
}

function listarLivros() {
    fetch(url, {
        method: "GET",
        headers: authHeaders()  
    })
    .then(response => {
        if (response.status === 403 || response.status === 401) {
            alert("Sessão expirada. Faça login novamente.");
            window.location.href = "index.html";
            return;
        }
        return response.json();
    })
    .then(data => {
        if (!data) return;
        const livros = data.content ?? data;
        const lista  = document.getElementById("listaLivros");
        const badge  = document.getElementById("countBadge");
        lista.innerHTML = "";
        badge.textContent = livros.length;

        if (livros.length === 0) {
            lista.innerHTML = `
                <div class="empty">
                    <div class="empty-icon">📖</div>
                    <p>Nenhum livro cadastrado ainda.</p>
                </div>`;
            return;
        }

        livros.forEach(livro => {
            const li       = document.createElement("li");
            const lidas    = livro.numeroDePaginasLidas ?? 0;
            const total    = livro.numeroDePaginas ?? 1;
            const faltam   = Math.max(total - lidas, 0);
            const pct      = total > 0 ? Math.min(Math.round((lidas / total) * 100), 100) : 0;
            const status   = lidas == 0 ? "❌ Não iniciado" : lidas >= total ? "✅ Concluído" : "🔄 Em andamento";
            const estrelas = livro.avaliacaoEstrelas == null ? "Não avaliado" : "⭐".repeat(livro.avaliacaoEstrelas ?? 0);

            li.innerHTML = `
                <div class="book-spine"></div>
                <div class="book-body">
                    <div class="book-title">📖 ${livro.nomeDoLivro}</div>
                    <div class="book-author">✍️ ${livro.nomeDoAutor}</div>
                    <div class="book-meta">
                        <span class="meta-chip">📅 ${livro.anoDeLancamento}</span>
                        <span class="meta-chip">📄 ${lidas}/${total} págs</span>
                        <span class="meta-chip">⏳ ${faltam} faltam</span>
                        <span class="meta-chip">${status}</span>
                        <span class="meta-chip">📚 ${livro.tipoDeLivro}</span>
                        <span class="meta-chip">${estrelas}</span>
                    </div>
                    <div class="progress-wrap">
                        <div class="progress-bar"><div class="fill" style="width:${pct}%"></div></div>
                        <span class="progress-pct">${pct}%</span>
                    </div>
                </div>
                <div class="book-actions">
                    <button title="Editar páginas lidas" onclick="alterarNumeroDePaginasLidas(${livro.id})">✏️</button>
                    <button class="btn-del" title="Remover" onclick="deletarLivro(${livro.id})">🗑️</button>
                    <button title="Avaliar" onclick="avaliarLivro(${livro.id})">⭐</button>
                </div>`;

            lista.appendChild(li);
        });
    })
    .catch(error => console.error("Erro ao listar:", error));
}

function deletarLivro(id) {
    if (!confirm("Remover este livro?")) return;
    fetch(`${url}/${id}`, {
        method: "DELETE",
        headers: authHeaders()  
    })
    .then(response => {
        if (!response.ok) throw new Error("Erro ao deletar");
        listarLivros();
    })
    .catch(error => alert("Erro: " + error.message));
}

function alterarNumeroDePaginasLidas(id) {
    const novasPaginasLidas = prompt("Digite o novo número de páginas lidas:");
    if (novasPaginasLidas === null) return;

    const valor = Number(novasPaginasLidas);
    if (isNaN(valor) || valor < 0) {
        alert("Digite um número válido!");
        return;
    }

    fetch(`${url}/${id}`, {
        method: "PUT",
        headers: authHeaders(),  
        body: JSON.stringify({ numeroDePaginasLidas: valor })
    })
    .then(response => {
        if (!response.ok) return response.text().then(msg => { throw new Error(msg); });
        listarLivros();
    })
    .catch(error => alert("Erro: " + error.message));
}

function avaliarLivro(id) {
    const avaliarEstrelas = prompt("Em quantas estrelas deseja avaliar (0 a 5):");
    if (avaliarEstrelas === null) return;

    const valor = Number(avaliarEstrelas);
    if (valor > 5 || valor < 0) {
        alert("Escolha um número entre 0 e 5");
        return;
    }

    fetch(`${url}/${id}`, {
        method: "PUT",
        headers: authHeaders(),  
        body: JSON.stringify({ avaliacaoEstrelas: valor })
    })
    .then(response => {
        if (!response.ok) return response.text().then(msg => { throw new Error(msg); });
        listarLivros();
    })
    .catch(error => alert("Erro: " + error.message));
}

listarLivros();