
package dominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Curso implements Comparable<Curso> {

    private String codigo;
    private String nomeCurso;
    private int duracaoSemestres;
    private String cpfProfessor; // pode ser vazio
    private List<Integer> matriculasAlunos;

    public Curso(String codigo, String nomeCurso, int duracaoSemestres) {
        this.codigo = codigo;
        this.nomeCurso = nomeCurso;
        this.duracaoSemestres = duracaoSemestres;
        this.cpfProfessor = "";
        this.matriculasAlunos = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

    public int getDuracaoSemestres() {
        return duracaoSemestres;
    }

    public String getCpfProfessor() {
        return cpfProfessor;
    }

    public void setCpfProfessor(String cpfProfessor) {
        this.cpfProfessor = cpfProfessor;
    }

    public List<Integer> getMatriculasAlunos() {
        return matriculasAlunos;
    }

    public void adicionarAluno(int matricula) {
        if (!matriculasAlunos.contains(matricula)) {
            matriculasAlunos.add(matricula);
        }
    }

    public void removerAluno(int matricula) {
        matriculasAlunos.removeIf(m -> m == matricula);
    }

    @Override
    public String toString() {
        return nomeCurso + " (" + codigo + ") | Duração: " + duracaoSemestres +
                " semestres | Prof.: " + (cpfProfessor == null || cpfProfessor.isBlank() ? "N/A" : cpfProfessor) +
                " | Alunos: " + matriculasAlunos.size();
    }

    @Override
    public int compareTo(Curso o) {
        if (o == null) return 1;
        int cmp = this.nomeCurso.compareToIgnoreCase(o.nomeCurso);
        if (cmp != 0) return cmp;
        return this.codigo.compareToIgnoreCase(o.codigo);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Curso)) return false;
        Curso curso = (Curso) o;
        return Objects.equals(codigo, curso.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}
