package Lists;

public class Pila<T> {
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

    public void push(T dato) {
        if(peek() == null) {
            testa = new Nodo(dato);
        }
        else {
            testa = new Nodo(dato, testa);
        }
    }

    public T pop() {
        if (peek() == null) return null;
        T temp = testa.getDato();
        testa = testa.getSucc();
        return temp;
    }

    public T peek() {
        return (testa == null) ? null : testa.getDato();
    }

    public static void main(String[] args) {
        Pila<Integer> pila = new Pila<>();

        pila.push(4);
        pila.push(10);
        pila.push(8);

        for (int i = 0; i < 3; i++) {
           System.out.println(pila.pop()); 
        }
    }
}
