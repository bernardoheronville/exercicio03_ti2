document.addEventListener('DOMContentLoaded', () => {

    const form = document.getElementById('form-aluno');
    const formTitle = document.getElementById('form-title');
    const tabelaBody = document.querySelector("#tabela-alunos tbody");
    const codigoInput = document.getElementById('codigo');
    const btnSalvar = document.getElementById('btn-salvar');
    const btnCancelar = document.getElementById('btn-cancelar');

    const resetarFormulario = () => {
        form.reset();
        codigoInput.readOnly = false;
        formTitle.textContent = 'Adicionar Novo Aluno';
        btnSalvar.textContent = 'Salvar Aluno';
        btnCancelar.style.display = 'none';
    };

    const listarAlunos = async () => {
        try {
            const response = await fetch('/aluno/list');
            if (!response.ok) throw new Error(`Erro na requisição: ${response.statusText}`);
            
            const alunos = await response.json();
            tabelaBody.innerHTML = ''; 

            alunos.forEach(aluno => {
                const tr = document.createElement('tr');
                tr.innerHTML = `
                    <td>${aluno.codigo}</td>
                    <td>${aluno.nome}</td>
                    <td>${aluno.idade}</td>
                    <td>${aluno.nota}</td>
                    <td>
                        <button class="btn-atualizar" data-codigo="${aluno.codigo}" data-nome="${aluno.nome}" data-idade="${aluno.idade}" data-nota="${aluno.nota}">Atualizar</button>
                        <button class="btn-excluir" data-codigo="${aluno.codigo}">Excluir</button>
                    </td>
                `;
                tabelaBody.appendChild(tr);
            });
        } catch (error) {
            console.error('Falha ao listar alunos:', error);
            tabelaBody.innerHTML = '<tr><td colspan="5">Não foi possível carregar os alunos.</td></tr>';
        }
    };
    
    const preencherFormularioParaAtualizar = (aluno) => {
        formTitle.textContent = 'Atualizar Aluno';
        codigoInput.value = aluno.codigo;
        codigoInput.readOnly = true; 
        document.getElementById('nome').value = aluno.nome;
        document.getElementById('idade').value = aluno.idade;
        document.getElementById('nota').value = aluno.nota;
        
        btnSalvar.textContent = 'Atualizar';
        btnCancelar.style.display = 'inline-block'; 
        window.scrollTo(0, 0); 
    };

    const salvarAluno = async (event) => {
        event.preventDefault();

        const aluno = {
            codigo: codigoInput.value,
            nome: document.getElementById('nome').value,
            idade: document.getElementById('idade').value,
            nota: document.getElementById('nota').value
        };

        if (codigoInput.readOnly) {
            await fetch(`/aluno/update/${aluno.codigo}`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                body: new URLSearchParams(aluno).toString()
            });
        } else { 
            await fetch('/aluno/insert', {
                method: 'POST',
                headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                body: new URLSearchParams(aluno).toString()
            });
        }

        resetarFormulario();
        listarAlunos();
    };

    const excluirAluno = async (codigo) => {
        if (confirm('Tem certeza que deseja excluir este aluno?')) {
            await fetch(`/aluno/delete/${codigo}`, { method: 'DELETE' });
            resetarFormulario(); 
            listarAlunos();
        }
    };

    form.addEventListener('submit', salvarAluno);
    btnCancelar.addEventListener('click', resetarFormulario);

    tabelaBody.addEventListener('click', (event) => {
        const target = event.target;
        if (target.classList.contains('btn-excluir')) {
            excluirAluno(target.dataset.codigo);
        }
        if (target.classList.contains('btn-atualizar')) {
            preencherFormularioParaAtualizar(target.dataset);
        }
    });

    listarAlunos();
});