package dominio;

public class Professor extends Pessoa {

    private String area;
    private double salario;

    public Professor(String cpf, String nome, String email, String area, double salario) {
        super(cpf, nome, email);
        this.area = area;
        this.salario = salario;
    }

    public String getArea() {
        return area;
    }

    public double getSalario() {
        return salario;
    }

    @Override
    public String toString() {
        return "Professor: " + getNome() + " | Área: " + area;
    }
}
