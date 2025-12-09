
package app.service;

import dominio.Professor;
import excecoes.NegocioException;
import repositorio.RepositorioArquivo;

import java.util.List;

public class ProfessorService {

    private final RepositorioArquivo<Professor> repoProf;

    public ProfessorService(RepositorioArquivo<Professor> repoProf) {
        this.repoProf = repoProf;
    }

    public void cadastrar(String cpf, String nome, String email, String area, double salario) {
        if (cpf == null || cpf.isBlank() || nome == null || nome.isBlank())
            throw new NegocioException("Dados inválidos para professor.");

        Professor p = new Professor(cpf, nome, email, area, salario);
        repoProf.salvar(p);
    }

    public Professor buscar(String cpf) {
        return repoProf.buscarPorId(cpf);
    }

    public List<Professor> listar() {
        return repoProf.listar();
    }

    public void remover(String cpf) {
        repoProf.remover(cpf);
    }
}
