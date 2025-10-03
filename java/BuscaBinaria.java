public class BuscaBinaria {
    public static int buscaBinaria(int[] v, int d) {
        int inicio = 0;
        int fim = v.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;

            if (v[meio] == d) {
                return meio; // encontrou
            } else if (v[meio] < d) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
        return -1; // não encontrou
    }

    public static void main(String[] args) {
        int[] vetor = { 2, 8, 11, 19, 23, 31, 45, 50, 67 };
        int procurado = 23;

        int pos = buscaBinaria(vetor, procurado);
        if (pos != -1) {
            System.out.println("Elemento encontrado na posição: " + pos);
        } else {
            System.out.println("Elemento não encontrado!");
        }
    }

}
