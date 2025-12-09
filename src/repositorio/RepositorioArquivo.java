package repositorio;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import excecoes.EntidadeNaoEncontradaException;
import excecoes.MatriculaRepetidaException;

public class RepositorioArquivo<T> implements Repositorio<T> {

    protected final String caminhoArquivo;
    protected final Function<T, String> extrairId;
    protected final Function<String, T> converterLinha;
    protected final Function<T, String> converterParaLinha;

    public RepositorioArquivo(
            String caminhoArquivo,
            Function<T, String> extrairId,
            Function<String, T> converterLinha,
            Function<T, String> converterParaLinha
    ) {
        this.caminhoArquivo = caminhoArquivo;
        this.extrairId = extrairId;
        this.converterLinha = converterLinha;
        this.converterParaLinha = converterParaLinha;
    }

    @Override
    public void salvar(T obj) {
        String id = extrairId.apply(obj);
        if (existe(id))
            throw new MatriculaRepetidaException(id);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo, true))) {
            bw.write(converterParaLinha.apply(obj));
            bw.newLine();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar no arquivo: " + caminhoArquivo, e);
        }
    }

    @Override
    public T buscarPorId(String id) {
        return listar().stream()
                .filter(obj -> extrairId.apply(obj).equals(id))
                .findFirst()
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Entidade", id));
    }

    @Override
    public List<T> listar() {
        List<T> lista = new ArrayList<>();
        File f = new File(caminhoArquivo);
        if (!f.exists()) return lista;

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null && !linha.trim().isEmpty()) {
                lista.add(converterLinha.apply(linha));
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler arquivo: " + caminhoArquivo, e);
        }
        return lista;
    }

    @Override
    public void remover(String id) {
        List<T> lista = listar();
        boolean removido = lista.removeIf(obj -> extrairId.apply(obj).equals(id));

        if (!removido)
            throw new EntidadeNaoEncontradaException("Entidade", id);

        regravarArquivo(lista);
    }

    public void atualizar(T obj) {
        String id = extrairId.apply(obj);
        List<T> lista = listar();

        boolean atualizado = false;

        for (int i = 0; i < lista.size(); i++) {
            if (extrairId.apply(lista.get(i)).equals(id)) {
                lista.set(i, obj);
                atualizado = true;
                break;
            }
        }

        if (!atualizado) {
            throw new EntidadeNaoEncontradaException("Entidade", id);
        }

        regravarArquivo(lista);
    }

    private void regravarArquivo(List<T> lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            for (T item : lista) {
                bw.write(converterParaLinha.apply(item));
                bw.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar alterações no arquivo: " + caminhoArquivo, e);
        }
    }

    protected boolean existe(String id) {
        return listar().stream().anyMatch(obj -> extrairId.apply(obj).equals(id));
    }
}
