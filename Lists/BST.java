package Lists;

import java.nio.channels.GatheringByteChannel;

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

        public NodoAlbero(NodoAlbero sx, T dato) {
            this.sx = sx;
            this.dato = dato;
            this.dx = null;
        }

        public NodoAlbero(T dato, NodoAlbero dx) {
            this.sx = null;
            this.dato = dato;
            this.dx = dx;
        }

        public NodoAlbero(NodoAlbero sx, T dato, NodoAlbero dx) {
            this.sx = sx;
            this.dato = dato;
            this.dx = dx;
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
}