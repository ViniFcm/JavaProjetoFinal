// src/app/Main.java
package app;

import app.service.AlunoService;
import app.service.CursoService;
import app.service.ProfessorService;
import dominio.Aluno;
import dominio.Curso;
import dominio.Professor;
import repositorio.RepositorioArquivo;
import util.LeitorAnotacao;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        RepositorioArquivo<Curso> repoCurso = new RepositorioArquivo<>(
                "cursos.txt",
                Curso::getCodigo,
                linha -> {
                    String[] p = linha.split(";", -1);
                    String codigo = p.length > 0 ? p[0] : "";
                    String nome = p.length > 1 ? p[1] : "";
                    int dur = p.length > 2 && !p[2].isEmpty() ? Integer.parseInt(p[2]) : 0;
                    String cpfProf = p.length > 3 ? p[3] : "";
                    String mats = p.length > 4 ? p[4] : "";

                    Curso c = new Curso(codigo, nome, dur);
                    c.setCpfProfessor(cpfProf == null ? "" : cpfProf);
                    if (mats != null && !mats.isEmpty()) {
                        Arrays.stream(mats.split(",")).filter(s -> !s.isEmpty()).forEach(m -> c.adicionarAluno(Integer.parseInt(m)));
                    }
                    return c;
                },
                c -> {
                    String mats = c.getMatriculasAlunos().stream().map(Object::toString).collect(Collectors.joining(","));
                    return c.getCodigo() + ";" + c.getNomeCurso() + ";" + c.getDuracaoSemestres() + ";" +
                            (c.getCpfProfessor() == null ? "" : c.getCpfProfessor()) + ";" + mats;
                }
        );

        RepositorioArquivo<Professor> repoProf = new RepositorioArquivo<>(
                "professores.txt",
                Professor::getCpf,
                linha -> {
                    String[] p = linha.split(";", -1);
                    String cpf = p.length > 0 ? p[0] : "";
                    String nome = p.length > 1 ? p[1] : "";
                    String email = p.length > 2 ? p[2] : "";
                    String area = p.length > 3 ? p[3] : "";
                    double salario = p.length > 4 && !p[4].isEmpty() ? Double.parseDouble(p[4]) : 0.0;
                    return new Professor(cpf, nome, email, area, salario);
                },
                prof -> prof.getCpf() + ";" + prof.getNome() + ";" + prof.getEmail() + ";" + prof.getArea() + ";" + prof.getSalario()
        );

        RepositorioArquivo<Aluno> repoAluno = new RepositorioArquivo<>(
                "alunos.txt",
                a -> String.valueOf(a.getMatricula()),
                linha -> {
                    String[] p = linha.split(";", -1);
                    String cpf = p.length > 0 ? p[0] : "";
                    String nome = p.length > 1 ? p[1] : "";
                    String email = p.length > 2 ? p[2] : "";
                    int matricula = p.length > 3 && !p[3].isEmpty() ? Integer.parseInt(p[3]) : 0;
                    String curso = p.length > 4 ? p[4] : "";
                    int ano = p.length > 5 && !p[5].isEmpty() ? Integer.parseInt(p[5]) : 0;
                    return new Aluno(cpf, nome, email, matricula, curso, ano);
                },
                a -> a.getCpf() + ";" + a.getNome() + ";" + a.getEmail() + ";" +
                        a.getMatricula() + ";" + a.getCurso() + ";" + a.getAnoIngresso()
        );

        CursoService cursoService = new CursoService(repoCurso);
        ProfessorService profService = new ProfessorService(repoProf);
        AlunoService alunoService = new AlunoService(repoAluno, repoCurso);

        while (true) {
            System.out.println("\n====== SISTEMA DE MATRÍCULAS ======");
            System.out.println("1 - Cursos");
            System.out.println("2 - Professores");
            System.out.println("3 - Alunos");
            System.out.println("4 - Ver Anotações");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            int op = Integer.parseInt(line);

            switch (op) {
                case 1 -> menuCursos(cursoService, profService);
                case 2 -> menuProfessores(profService);
                case 3 -> menuAlunos(alunoService);
                case 4 -> verificarAnotacoes();
                case 0 -> { System.out.println("Encerrando..."); System.exit(0); }
            }
        }
    }

    private static void menuCursos(CursoService service, ProfessorService profService) {
        System.out.println("\n--- CURSOS ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Listar");
        System.out.println("3 - Buscar");
        System.out.println("4 - Remover");
        System.out.print("Opção: ");

        int op = Integer.parseInt(sc.nextLine());

        switch (op) {
            case 1 -> {
                System.out.print("Código: ");
                String c = sc.nextLine();
                System.out.print("Nome: ");
                String n = sc.nextLine();
                System.out.print("Duração (semestres): ");
                int d = Integer.parseInt(sc.nextLine());
                System.out.print("CPF do professor responsável (enter para vazio): ");
                String cpfProf = sc.nextLine();
                service.cadastrar(c, n, d, cpfProf.isBlank() ? "" : cpfProf);
            }
            case 2 -> service.listar().forEach(System.out::println);
            case 3 -> {
                System.out.print("Código: ");
                System.out.println(service.buscar(sc.nextLine()));
            }
            case 4 -> {
                System.out.print("Código: ");
                service.remover(sc.nextLine());
            }
        }
    }

    private static void menuProfessores(ProfessorService service) {
        System.out.println("\n--- PROFESSORES ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Listar");
        System.out.println("3 - Buscar");
        System.out.println("4 - Remover");
        System.out.print("Opção: ");

        int op = Integer.parseInt(sc.nextLine());

        switch (op) {
            case 1 -> {
                System.out.print("CPF: ");
                String cpf = sc.nextLine();
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Área: ");
                String area = sc.nextLine();
                System.out.print("Salário: ");
                double salario = Double.parseDouble(sc.nextLine());
                service.cadastrar(cpf, nome, email, area, salario);
            }
            case 2 -> service.listar().forEach(System.out::println);
            case 3 -> {
                System.out.print("CPF: ");
                System.out.println(service.buscar(sc.nextLine()));
            }
            case 4 -> {
                System.out.print("CPF: ");
                service.remover(sc.nextLine());
            }
        }
    }

    private static void menuAlunos(AlunoService service) {
        System.out.println("\n--- ALUNOS ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Listar");
        System.out.println("3 - Buscar");
        System.out.println("4 - Remover");
        System.out.print("Opção: ");

        int op = Integer.parseInt(sc.nextLine());

        switch (op) {
            case 1 -> {
                System.out.print("CPF: ");
                String cpf = sc.nextLine();
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Matrícula: ");
                int mat = Integer.parseInt(sc.nextLine());
                System.out.print("Código do curso: ");
                String c = sc.nextLine();
                System.out.print("Ano de ingresso: ");
                int ano = Integer.parseInt(sc.nextLine());
                service.cadastrar(cpf, nome, email, mat, c, ano);
            }
            case 2 -> service.listar().forEach(System.out::println);
            case 3 -> {
                System.out.print("Matrícula: ");
                System.out.println(service.buscar(Integer.parseInt(sc.nextLine())));
            }
            case 4 -> {
                System.out.print("Matrícula: ");
                service.remover(Integer.parseInt(sc.nextLine()));
            }
        }
    }

    private static void verificarAnotacoes() {
        System.out.println("\n--- ANOTAÇÕES ---");
        LeitorAnotacao.imprimirParaTodas(
                "dominio.Aluno",
                "dominio.Professor",
                "dominio.Curso"
        );
    }
}
