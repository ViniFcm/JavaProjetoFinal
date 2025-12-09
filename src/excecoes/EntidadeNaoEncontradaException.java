package excecoes;

public class EntidadeNaoEncontradaException extends NegocioException {
    public EntidadeNaoEncontradaException(String entidade, String id) {
        super(entidade + " com ID '" + id + "' não encontrada.");
    }
}
