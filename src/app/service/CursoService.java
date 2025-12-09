// src/app/service/CursoService.java
package app.service;

import dominio.Curso;
import excecoes.NegocioException;
import ordenacao.MergeSort;
import repositorio.RepositorioArquivo;
import arvore.ArvoreAVL;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CursoService {

    private final RepositorioArquivo<Curso> repo;
    private ArvoreAVL<String> indice;

    public CursoService(RepositorioArquivo<Curso> repo) {
        this.repo = repo;
        rebuildIndice();
    }

    public void cadastrar(String codigo, String nome, int duracao, String cpfProfessor) {
        if (codigo == null || codigo.isBlank() || nome == null || nome.isBlank())
            throw new NegocioException("Dados inválidos para curso.");

        // checar duplicidade por código
        boolean existe = repo.listar().stream().anyMatch(c -> c.getCodigo().equalsIgnoreCase(codigo));
        if (existe) throw new NegocioException("Já existe um curso com o código informado.");

        Curso c = new Curso(codigo, nome, duracao);
        if (cpfProfessor != null && !cpfProfessor.isBlank()) c.setCpfProfessor(cpfProfessor);
        repo.salvar(c);
        rebuildIndice();
    }

    public Curso buscar(String codigo) {
        return repo.buscarPorId(codigo);
    }

    public List<Curso> listar() {
        return repo.listar();
    }

    public List<Curso> listarOrdenadoPorNome() {
        List<Curso> copia = new ArrayList<>(repo.listar());
        MergeSort<Curso> ms = new MergeSort<>();
        ms.ordenar(copia);
        return copia;
    }

    public void remover(String codigo) {
        repo.remover(codigo);
        rebuildIndice();
    }

    public void atualizar(Curso c) {
        repo.atualizar(c);
        rebuildIndice();
    }

    public void vincularProfessor(String codigoCurso, String cpfProfessor) {
        Curso c = repo.buscarPorId(codigoCurso);
        c.setCpfProfessor(cpfProfessor);
        repo.atualizar(c);
        rebuildIndice();
    }

    public List<Integer> listarMatriculasDoCurso(String codigoCurso) {
        Curso c = repo.buscarPorId(codigoCurso);
        return new ArrayList<>(c.getMatriculasAlunos());
    }

    public void removerAlunoDoCurso(String codigoCurso, int matricula) {
        Curso c = repo.buscarPorId(codigoCurso);
        c.removerAluno(matricula);
        repo.atualizar(c);
    }

    public void adicionarAlunoAoCurso(String codigoCurso, int matricula) {
        Curso c = repo.buscarPorId(codigoCurso);
        c.adicionarAluno(matricula);
        repo.atualizar(c);
    }

    public List<String> imprimirIndiceOrdenado() {
        rebuildIndice(); // garante índice atualizado
        // coletar em-ordem a partir da árvore usando emOrdem() que imprime direto;
        // como método emOrdem da árvore imprime valores, para retornar lista convertemos via listar()
        // Construíremos lista manualmente a partir dos cursos ordenados
        return listarOrdenadaDeCodigos();
    }

    private List<String> listarOrdenadaDeCodigos() {
        // usar ordenação em memória para obter códigos ordenados por nome do curso
        return listarOrdenadoPorNome().stream()
                .map(Curso::getCodigo)
                .collect(Collectors.toList());
    }

    private void rebuildIndice() {
        this.indice = new ArvoreAVL<>();
        for (Curso c : repo.listar()) {
            if (c != null && c.getCodigo() != null) {
                indice.inserir(c.getCodigo());
            }
        }
    }
}
