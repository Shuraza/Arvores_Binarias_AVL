public class Main {
    public static void main(String[] args) {
        ArvoreAVL arvore = new ArvoreAVL();

        System.out.println("Teste 1: Inserindo valores do Exercício 1 (40, 20, 60, 10, 30, 25)");
        int[] valores = {40, 20, 60, 10, 30, 25};

        for (int v : valores) {
            System.out.println("Inserindo: " + v);
            arvore.inserir(v);
        }
        arvore.exibir();
    }
}