public  class BuscaLinear {
            public static int buscaLinear(int[] v, int d) {
                for (int i = 0; i < v.length; i++) {
                    if (v[i] == d) {
                        return i; // encontrou
                    }
                }
                return -1; // não encontrou
            }

            public static void main(String[] args) {
                int[] vetor = { 10, 23, 7, 50, 90 };
                int procurado = 50;

                int pos = buscaLinear(vetor, procurado);
                if (pos != -1) {
                    System.out.println("Elemento encontrado na posição: " + pos);
                } else {
                    System.out.println("Elemento não encontrado!");
                }
            }

    
}
