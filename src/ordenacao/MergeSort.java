package ordenacao;

import java.util.List;
import java.util.ArrayList;

public class MergeSort<T extends Comparable<T>> implements Ordenacao<T> {

    @Override
    public void ordenar(List<T> lista) {
        if (lista == null || lista.size() < 2) return;
        mergeSort(lista);
    }

    private void mergeSort(List<T> lista) {
        int tamanho = lista.size();
        if (tamanho < 2) return;

        int meio = tamanho / 2;
        List<T> esquerda = new ArrayList<>(lista.subList(0, meio));
        List<T> direita = new ArrayList<>(lista.subList(meio, tamanho));

        mergeSort(esquerda);
        mergeSort(direita);

        merge(lista, esquerda, direita);
    }

    private void merge(List<T> lista, List<T> esquerda, List<T> direita) {
        int i = 0, j = 0, k = 0;

        while (i < esquerda.size() && j < direita.size()) {
            if (esquerda.get(i).compareTo(direita.get(j)) <= 0) {
                lista.set(k++, esquerda.get(i++));
            } else {
                lista.set(k++, direita.get(j++));
            }
        }

        while (i < esquerda.size()) {
            lista.set(k++, esquerda.get(i++));
        }

        while (j < direita.size()) {
            lista.set(k++, direita.get(j++));
        }
    }
}
