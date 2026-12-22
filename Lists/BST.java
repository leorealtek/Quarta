package Lists;

import java.util.function.Consumer;

public class BST<T extends Comparable<T>> {
    private class NodoAlbero {
        private NodoAlbero sx;
        private final T dato;
        private NodoAlbero dx;
        
        public NodoAlbero(T dato) {
            this.sx = null;
            this.dato = dato;
            this.dx = null;
        }

        public T getDato() {
            return dato;
        }

        public NodoAlbero getSx() {
            return sx;
        }

        public NodoAlbero getDx() {
            return dx;
        }

        public void setSx(NodoAlbero sx) {
            this.sx = sx;
        }

        public void setDx(NodoAlbero dx) {
            this.dx = dx;
        }
    }
    
    private NodoAlbero radice;

    public boolean cerca(T dato) {
        return cercaAux(dato, this.radice);
    }

    private boolean cercaAux(T dato, NodoAlbero n) {
        if (n == null) return false;
        if (n.getDato().compareTo(dato) == 0) return true;
        if (n.getDato().compareTo(dato) > 0) return cercaAux(dato, n.getSx());
        return cercaAux(dato, n.getDx());
    }

    public void inserisci(T dato) {
        if (this.radice == null) this.radice = new NodoAlbero(dato);
        else inserisciAux(dato, this.radice);
    }

    private void inserisciAux(T dato, NodoAlbero n) {
        int cmp = n.getDato().compareTo(dato);
        if (cmp > 0) {
            if (n.getSx() == null) n.setSx(new NodoAlbero(dato));
            else inserisciAux(dato, n.getSx());
        }
        else if (cmp < 0) {
            if (n.getDx() == null) n.setDx(new NodoAlbero(dato));
            else inserisciAux(dato, n.getDx());
        }
    }

    public List<T> toList() {
        List<T> lista = new List<>();

        if (this.radice != null) {
            Queue<NodoAlbero> coda = new Queue<>();
            coda.enqueue(radice);
            while (!coda.isEmpty()) {
                NodoAlbero estratto = coda.dequeue();
                if (estratto == null) continue; 
                lista.add(estratto.getDato());
                coda.enqueue(estratto.getSx());
                coda.enqueue(estratto.getDx());
            }
        }
        return lista;
    }

    public void heapSort() {
        List<T> lista = toList();
        List<T> risultato = new List<>();

        int index = lista.length() / 2 - 1;

        for (int j = index; j >= 0; j--) {
            heapify(lista, j);
        }

        while (!lista.isEmpty()) {
            lista.swap(0, lista.length() - 1);
            risultato.insert(lista.get(lista.length() - 1), 0);
            lista.remove(lista.length() - 1);
            heapify(lista, 0);
        }

        risultato.print();
    }

    private void heapify(List<T> list, int index) {
        int i = index * 2 + 1;
        if (i + 1 >= list.length()) return;

        T sx = list.get(i);
        T e = list.get(index);
        T dx = list.get(i + 1);
    
        if (sx.compareTo(e) > 0) {
            if(sx.compareTo(dx) > 0) {
                list.swap(index, i);
                heapify(list, i);
            }
            else {
                list.swap(index, i + 1);
                heapify(list, i + 1);
            }
        }
        else {
            if (dx.compareTo(e) > 0) {
                list.swap(index, i + 1);
                heapify(list, i + 1);
            }
        }
    }

    public void preordine(Consumer<T> c){
        this.preordineAux(c, this.radice);
    }

    private void preordineAux(Consumer<T> c, NodoAlbero n){
        if (n == null) return;
        c.accept(n.getDato());
        this.preordineAux(c, n.getSx());
        this.preordineAux(c, n.getDx());
    }

    public void ordine(Consumer<T> c){
        this.ordineAux(c, this.radice);
    }

    private void ordineAux(Consumer<T> c, NodoAlbero n){
        if (n == null) return;
        this.preordineAux(c, n.getSx());
        c.accept(n.getDato());
        this.ordineAux(c, n.getDx());
    }

    public void postordine(Consumer<T> c){
        this.postordineAux(c, this.radice);
    }

    private void postordineAux(Consumer<T> c, NodoAlbero n){
        if (n == null) return;
        this.preordineAux(c, n.getSx());
        this.ordineAux(c, n.getDx());
        c.accept(n.getDato());
    }

    public static void main(String[] args) {
        BST<Integer> albero = new BST<>();
        albero.inserisci(3);
        albero.inserisci(7);
        albero.inserisci(1);
        albero.inserisci(9);
        albero.heapSort();
    }
}