public class Deque {
    private No inicio;
    private No fim;
    private int tamanho;

    public boolean estaVazio() {
        return tamanho == 0;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void inserirFim(char dado) {
        No novo = new No(dado);
        if (estaVazio()) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
        tamanho++;
    }

    public char removerInicio() {
        if (estaVazio()) {
            throw new IllegalStateException("Deque vazio");
        }
        char valor = inicio.dado;
        inicio = inicio.proximo;
        if (inicio != null) {
            inicio.anterior = null;
        } else {
            fim = null;
        }
        tamanho--;
        return valor;
    }

    public char removerFim() {
        if (estaVazio()) {
            throw new IllegalStateException("Deque vazio");
        }
        char valor = fim.dado;
        fim = fim.anterior;
        if (fim != null) {
            fim.proximo = null;
        } else {
            inicio = null;
        }
        tamanho--;
        return valor;
    }
}