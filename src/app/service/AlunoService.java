
package app.service;

import dominio.Aluno;
import dominio.Curso;
import excecoes.NegocioException;
import repositorio.RepositorioArquivo;

import java.util.List;

public class AlunoService {

    private final RepositorioArquivo<Aluno> repoAluno;
    private final RepositorioArquivo<Curso> repoCurso;

    public AlunoService(RepositorioArquivo<Aluno> repoAluno,
                        RepositorioArquivo<Curso> repoCurso) {
        this.repoAluno = repoAluno;
        this.repoCurso = repoCurso;
    }

    public void cadastrar(String cpf, String nome, String email,
                          int matricula, String codigoCurso, int anoIngresso) {

        if (cpf == null || cpf.isBlank() || nome == null || nome.isBlank())
            throw new NegocioException("Dados inválidos para aluno.");

        Curso curso = repoCurso.buscarPorId(codigoCurso); // lança se não existir

        Aluno a = new Aluno(cpf, nome, email, matricula, codigoCurso, anoIngresso);

        repoAluno.salvar(a);

        // vincular ao curso e atualizar
        curso.adicionarAluno(matricula);
        repoCurso.atualizar(curso);
    }

    public Aluno buscar(int matricula) {
        return repoAluno.buscarPorId(String.valueOf(matricula));
    }

    public List<Aluno> listar() {
        return repoAluno.listar();
    }

    public void remover(int matricula) {
        Aluno a = repoAluno.buscarPorId(String.valueOf(matricula));
        // remover do repositório de alunos
        repoAluno.remover(String.valueOf(matricula));
        // remover do curso vinculado
        Curso curso = repoCurso.buscarPorId(a.getCurso());
        curso.removerAluno(matricula);
        repoCurso.atualizar(curso);
    }
}
