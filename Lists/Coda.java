package Lists;

public class Coda<T> {
    protected class Nodo {
        private T dato;
        private Nodo succ;
         
        public Nodo(T dato) {
            this.dato = dato;
            this.succ = null;
        }

        public Nodo(T data, Nodo succ) {
            this.dato = data;
            this.succ = succ;
        }

        public T getDato() {
            return this.dato;
        }

        public Nodo getSucc() {
            return this.succ;
        }

        public void setSucc(Nodo succ) {
            this.succ = succ;
        }
    }

    private Nodo testa;
    private Nodo coda;

    public void enqueue(T dato) {
        if (isEmpty()) {
            testa = new Nodo(dato);
            coda = testa;
        }
        else {
            coda.setSucc(new Nodo(dato));
            coda = coda.getSucc();
        }
    }

    public T dequeue() {
        T temp = testa.getDato();
        testa = testa.getSucc();
        return temp;
    }

    public boolean isEmpty() {
        return testa == null;
    }

    public static void main(String[] args) {
        Coda<Integer> coda = new Coda<>();

        coda.enqueue(3);
        coda.enqueue(9);
        coda.enqueue(10);
        for (int i = 0; i < 3; i++) {
            System.out.println(coda.dequeue());
        }
    }
}
