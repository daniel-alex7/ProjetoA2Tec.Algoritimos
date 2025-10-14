import java.util.Scanner;

class Produto {
    String nome;
    double preco;

    Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }
}

public class SistemaProdutos {

    // Ordena produtos por preço (Bubble Sort)
    public static void bubbleSortPorPreco(Produto[] produtos) {
        int n = produtos.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (produtos[j].preco > produtos[j + 1].preco) {
                    Produto temp = produtos[j];
                    produtos[j] = produtos[j + 1];
                    produtos[j + 1] = temp;
                }
            }
        }
    }

    // Ordena produtos por nome (Insertion Sort)
    public static void insertionSortPorNome(Produto[] produtos) {
        for (int i = 1; i < produtos.length; i++) {
            Produto chave = produtos[i];
            int j = i - 1;
            while (j >= 0 && produtos[j].nome.compareToIgnoreCase(chave.nome) > 0) {
                produtos[j + 1] = produtos[j];
                j--;
            }
            produtos[j + 1] = chave;
        }
    }

    public static void listar(Produto[] produtos) {
        System.out.println("\nLista de produtos:");
        for (Produto p : produtos) {
            System.out.println("- " + p.nome + " | R$" + p.preco);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Produto[] produtos = {
            new Produto("Mouse", 80.0),
            new Produto("Teclado", 150.0),
            new Produto("Monitor", 700.0),
            new Produto("Cabo HDMI", 30.0),
            new Produto("Webcam", 200.0)
        };

        System.out.println("=== SISTEMA DE PRODUTOS ===");
        listar(produtos);

        System.out.println("\nEscolha como deseja ordenar:");
        System.out.println("1 - Por preço (Bubble Sort)");
        System.out.println("2 - Por nome (Insertion Sort)");
        int opcao = sc.nextInt();

        if (opcao == 1) {
            bubbleSortPorPreco(produtos);
        } else if (opcao == 2) {
            insertionSortPorNome(produtos);
        } else {
            System.out.println("Opção inválida.");
            return;
        }

        listar(produtos);
        sc.close();
    }
}
