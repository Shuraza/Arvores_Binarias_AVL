public class NodoAVL {
    int valor;
    int altura;
    NodoAVL esquerdo;
    NodoAVL direito;
    NodoAVL pai;

    public NodoAVL(int valor) {
        this.valor = valor;
        this.altura = 1;
        this.esquerdo = null;
        this.direito = null;
        this.pai = null;
    }
}