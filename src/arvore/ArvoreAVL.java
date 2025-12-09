package arvore;

public class ArvoreAVL<T extends Comparable<T>> {

    private No<T> raiz;

    public void inserir(T valor) {
        raiz = inserir(raiz, valor);
    }

    private No<T> inserir(No<T> no, T valor) {
        if (no == null) return new No<>(valor);

        int cmp = valor.compareTo(no.getValor());
        if (cmp < 0) {
            no.setEsquerda(inserir(no.getEsquerda(), valor));
        } else if (cmp > 0) {
            no.setDireita(inserir(no.getDireita(), valor));
        } else {
            return no;
        }

        atualizarAltura(no);
        return balancear(no);
    }

    private void atualizarAltura(No<T> no) {
        int esq = no.getEsquerda() == null ? 0 : no.getEsquerda().getAltura();
        int dir = no.getDireita() == null ? 0 : no.getDireita().getAltura();
        no.setAltura(Math.max(esq, dir) + 1);
    }

    private int fatorBalanceamento(No<T> no) {
        int esq = no.getEsquerda() == null ? 0 : no.getEsquerda().getAltura();
        int dir = no.getDireita() == null ? 0 : no.getDireita().getAltura();
        return esq - dir;
    }

    private No<T> balancear(No<T> no) {
        int fb = fatorBalanceamento(no);

        if (fb > 1) {
            if (fatorBalanceamento(no.getEsquerda()) < 0) {
                no.setEsquerda(rotacaoEsquerda(no.getEsquerda()));
            }
            return rotacaoDireita(no);
        }

        if (fb < -1) {
            if (fatorBalanceamento(no.getDireita()) > 0) {
                no.setDireita(rotacaoDireita(no.getDireita()));
            }
            return rotacaoEsquerda(no);
        }

        return no;
    }

    private No<T> rotacaoDireita(No<T> y) {
        No<T> x = y.getEsquerda();
        No<T> t2 = x.getDireita();

        x.setDireita(y);
        y.setEsquerda(t2);

        atualizarAltura(y);
        atualizarAltura(x);

        return x;
    }

    private No<T> rotacaoEsquerda(No<T> x) {
        No<T> y = x.getDireita();
        No<T> t2 = y.getEsquerda();

        y.setEsquerda(x);
        x.setDireita(t2);

        atualizarAltura(x);
        atualizarAltura(y);

        return y;
    }

    public void emOrdem() {
        emOrdem(raiz);
    }

    private void emOrdem(No<T> no) {
        if (no == null) return;
        emOrdem(no.getEsquerda());
        System.out.println(no.getValor());
        emOrdem(no.getDireita());
    }
}
