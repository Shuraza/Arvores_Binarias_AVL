public class ArvoreAVL {
    NodoAVL raiz;

    private int altura(NodoAVL no) {
        if (no == null) return 0;
        return no.altura;
    }

    private int max(int a, int b) {
        return (a > b) ? a : b;
    }

    public int getFatorBalanceamento(NodoAVL no) {
        if (no == null) return 0;
        return altura(no.esquerdo) - altura(no.direito);
    }

    private NodoAVL rotacaoDireita(NodoAVL desbalanceado) {
        NodoAVL filhoEsquerdo = desbalanceado.esquerdo;
        NodoAVL subArvore = filhoEsquerdo.direito;

        filhoEsquerdo.direito = desbalanceado;
        desbalanceado.esquerdo = subArvore;

        if (subArvore != null) {
            subArvore.pai = desbalanceado;
        }

        filhoEsquerdo.pai = desbalanceado.pai;
        desbalanceado.pai = filhoEsquerdo;

        desbalanceado.altura = max(altura(desbalanceado.esquerdo), altura(desbalanceado.direito)) + 1;
        filhoEsquerdo.altura = max(altura(filhoEsquerdo.esquerdo), altura(filhoEsquerdo.direito)) + 1;

        return filhoEsquerdo;
    }

    private NodoAVL rotacaoEsquerda(NodoAVL desbalanceado) {
        NodoAVL filhoDireito = desbalanceado.direito;
        NodoAVL subArvore = filhoDireito.esquerdo;

        filhoDireito.esquerdo = desbalanceado;
        desbalanceado.direito = subArvore;

        if (subArvore != null) {
            subArvore.pai = desbalanceado;
        }

        filhoDireito.pai = desbalanceado.pai;
        desbalanceado.pai = filhoDireito;

        desbalanceado.altura = max(altura(desbalanceado.esquerdo), altura(desbalanceado.direito)) + 1;
        filhoDireito.altura = max(altura(filhoDireito.esquerdo), altura(filhoDireito.direito)) + 1;

        return filhoDireito;
    }

    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
        if (raiz != null) {
            raiz.pai = null;
        }
    }

    private NodoAVL inserirRecursivo(NodoAVL no, int valor) {
        if (no == null) return new NodoAVL(valor);

        if (valor < no.valor) {
            no.esquerdo = inserirRecursivo(no.esquerdo, valor);
            no.esquerdo.pai = no;
        } else if (valor > no.valor) {
            no.direito = inserirRecursivo(no.direito, valor);
            no.direito.pai = no;
        } else {
            return no;
        }

        no.altura = 1 + max(altura(no.esquerdo), altura(no.direito));
        int fb = getFatorBalanceamento(no);

        if (fb > 1 && valor < no.esquerdo.valor) {
            return rotacaoDireita(no);
        }
        if (fb < -1 && valor > no.direito.valor) {
            return rotacaoEsquerda(no);
        }
        if (fb > 1 && valor > no.esquerdo.valor) {
            no.esquerdo = rotacaoEsquerda(no.esquerdo);
            no.esquerdo.pai = no;
            return rotacaoDireita(no);
        }
        if (fb < -1 && valor < no.direito.valor) {
            no.direito = rotacaoDireita(no.direito);
            no.direito.pai = no;
            return rotacaoEsquerda(no);
        }

        return no;
    }

    public void imprimirPreOrdem(NodoAVL no) {
        if (no != null) {
            System.out.println("Nó: " + no.valor + " | Altura: " + no.altura + " | FB: " + getFatorBalanceamento(no));
            imprimirPreOrdem(no.esquerdo);
            imprimirPreOrdem(no.direito);
        }
    }

    public void exibir() {
        System.out.println("Estrutura da Árvore AVL (Pré-ordem)");
        imprimirPreOrdem(raiz);
    }
}