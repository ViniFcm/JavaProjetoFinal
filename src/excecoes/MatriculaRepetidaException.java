package excecoes;

public class MatriculaRepetidaException extends NegocioException {
    public MatriculaRepetidaException(String matricula) {
        super("A matrícula '" + matricula + "' já está registrada.");
    }
}
