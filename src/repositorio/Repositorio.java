package repositorio;

import java.util.List;

public interface Repositorio<T> {
    void salvar(T obj);
    T buscarPorId(String id);
    List<T> listar();
    void remover(String id);
}

