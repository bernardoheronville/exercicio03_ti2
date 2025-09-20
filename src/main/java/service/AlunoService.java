package service;

import dao.AlunoDAO;
import model.Aluno;

import com.google.gson.Gson;
import spark.Request;
import spark.Response;

public class AlunoService {

    private AlunoDAO dao = new AlunoDAO();
    private final Gson gson = new Gson();

    public Object insert(Request request, Response response) {
        int codigo = Integer.parseInt(request.queryParams("codigo"));
        String nome = request.queryParams("nome");
        int idade = Integer.parseInt(request.queryParams("idade"));
        double nota = Double.parseDouble(request.queryParams("nota"));
        
        Aluno aluno = new Aluno(codigo, nome, idade, nota);
        
        if (dao.inserirAluno(aluno)) {
            response.status(201); 
            return "Aluno inserido com sucesso!";
        } else {
            response.status(500); 
            return "Erro ao inserir aluno.";
        }
    }
    
    public Object update(Request request, Response response) {
        int codigo = Integer.parseInt(request.params(":codigo"));
        
        Aluno aluno = dao.get(codigo);

        if (aluno != null) {
            aluno.setNome(request.queryParams("nome"));
            aluno.setIdade(Integer.parseInt(request.queryParams("idade")));
            aluno.setNota(Double.parseDouble(request.queryParams("nota")));
            
            dao.atualizarAluno(aluno);
            response.status(200); 
            return "Aluno atualizado com sucesso!";
        } else {
            response.status(404); 
            return "Aluno não encontrado.";
        }
    }
    
    public Object delete(Request request, Response response) {
        int codigo = Integer.parseInt(request.params(":codigo"));
        
        if (dao.excluirAluno(codigo)) {
            response.status(200); 
            return "Aluno excluído com sucesso!";
        } else {
            response.status(500); 
            return "Erro ao excluir aluno.";
        }
    }
    
    public Object get(Request request, Response response) {
        int codigo = Integer.parseInt(request.params(":codigo"));      
        Aluno aluno = dao.get(codigo);
        
        if (aluno != null) {
            response.status(200); 
            response.type("application/json");
            return gson.toJson(aluno);
        } else {
            response.status(404); 
            return "Aluno não encontrado";
        }
    }

    public Object getAll(Request request, Response response) {
        response.status(200);
        response.type("application/json");
        return gson.toJson(dao.getAll());
    }
}