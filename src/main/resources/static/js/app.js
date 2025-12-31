const API_URL = '/api/investimentos';

// Ao carregar a página
document.addEventListener('DOMContentLoaded', () => {
    carregarInvestimentos();
    carregarResumo();
    carregarSugestoes(); // Carrega o autocomplete
});

// Formatadores
const formatarMoeda = (valor) => {
    return new Intl.NumberFormat('pt-BR', {
        style: 'currency',
        currency: 'BRL'
    }).format(valor);
};

const formatarData = (dataStr) => {
    if (!dataStr) return '-';
    // Assume yyyy-mm-dd
    const [ano, mes, dia] = dataStr.split('-');
    return `${dia}/${mes}/${ano}`;
};

// --- Funções de API ---

// 1. Carregar Lista (Tabela)
async function carregarInvestimentos() {
    try {
        const response = await fetch(API_URL);
        const investimentos = await response.json();
        renderizarTabela(investimentos);
    } catch (error) {
        console.error('Erro ao buscar investimentos:', error);
        alert('Erro ao carregar dados. Verifique o console.');
    }
}

// 2. Carregar Resumo (Cards)
async function carregarResumo() {
    try {
        const response = await fetch(`${API_URL}/resumo`);
        const resumo = await response.json();

        // Atualiza os valores nos cards
        animarValor('totalInvestido', resumo.totalInvestido || 0);
        animarValor('totalCompras', resumo.totalCompras || 0);
        animarValor('totalVendas', resumo.totalVendas || 0);

    } catch (error) {
        console.error('Erro ao buscar resumo:', error);
    }
}

// 2.1 Carregar Sugestões (Autocomplete)
async function carregarSugestoes() {
    try {
        const response = await fetch(`${API_URL}/ativos`);
        const listaAtivos = await response.json();

        const datalist = document.getElementById('listaSugestoes');
        datalist.innerHTML = ''; // Limpa antes de preencher

        listaAtivos.forEach(ativo => {
            const option = document.createElement('option');
            option.value = ativo;
            datalist.appendChild(option);
        });

    } catch (error) {
        console.error('Erro ao buscar sugestões:', error);
    }
}

// 3. Salvar Novo Investimento
async function salvarInvestimento(event) {
    event.preventDefault(); // Não recarregar a página

    const investimento = {
        nomeDoAtivo: document.getElementById('nomeAtivo').value,
        tipo: document.getElementById('tipoOperacao').value, // COMPRA ou VENDA
        quantidade: parseInt(document.getElementById('quantidade').value),
        valorUnitario: parseFloat(document.getElementById('valorUnitario').value),
        dataDaOperacao: document.getElementById('dataOperacao').value
    };

    try {
        const response = await fetch(API_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(investimento)
        });

        if (response.ok) {
            // Limpa form e fecha modal
            document.getElementById('formInvestimento').reset();
            const modal = bootstrap.Modal.getInstance(document.getElementById('modalNovoInvestimento'));
            modal.hide();

            // Recarrega dados
            carregarInvestimentos();
            carregarResumo();

            Swal.fire({
                icon: 'success',
                title: 'Sucesso!',
                text: 'Operação registrada na carteira.',
                timer: 2000,
                showConfirmButton: false,
                background: '#202024',
                color: '#e1e1e6'
            });
        } else {
            Swal.fire({
                icon: 'error',
                title: 'Erro',
                text: 'Não foi possível salvar a operação.',
                background: '#202024',
                color: '#e1e1e6'
            });
        }
    } catch (error) {
        console.error('Erro no cadastro:', error);
        Swal.fire({
            icon: 'error',
            title: 'Erro de Conexão',
            text: 'Verifique se o backend está rodando.',
            background: '#202024',
            color: '#e1e1e6'
        });
    }
}

// --- Funções de Renderização ---

function renderizarTabela(lista) {
    const tbody = document.getElementById('tabelaCorpo');
    tbody.innerHTML = '';

    lista.forEach(inv => {
        const tr = document.createElement('tr');

        const badgeClass = inv.tipo === 'COMPRA' ? 'badge-compra' : 'badge-venda';
        const totalOperacao = inv.quantidade * inv.valorUnitario;

        tr.innerHTML = `
            <td>${inv.nomeDoAtivo}</td>
            <td><span class="${badgeClass}">${inv.tipo}</span></td>
            <td>${inv.quantidade}</td>
            <td>${formatarMoeda(inv.valorUnitario)}</td>
            <td>${formatarMoeda(totalOperacao)}</td>
            <td>${formatarData(inv.dataDaOperacao)}</td>
        `;

        tbody.appendChild(tr);
    });
}

// Animação simples de números
function animarValor(elementId, valorFinal) {
    const elemento = document.getElementById(elementId);
    elemento.innerText = formatarMoeda(valorFinal);
    // (Poderíamos adicionar uma animação de contagem aqui se quisesse ser muito 'fancy')
}

// Vincular evento de submit
document.getElementById('formInvestimento').addEventListener('submit', salvarInvestimento);
