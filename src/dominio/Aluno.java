
package dominio;

public class Aluno extends Pessoa {

    private int matricula;
    private String curso; // código do curso
    private int anoIngresso;

    public Aluno(String cpf, String nome, String email, int matricula, String curso, int anoIngresso) {
        super(cpf, nome, email);
        this.matricula = matricula;
        this.curso = curso;
        this.anoIngresso = anoIngresso;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getCurso() {
        return curso;
    }

    public int getAnoIngresso() {
        return anoIngresso;
    }

    @Override
    public String toString() {
        return "Aluno: " + getNome() + " - Matrícula: " + matricula + " | Curso: " + curso;
    }
}
