import java.util.*;

public class SistemaRotas {

    private Map<String, List<String>> grafo = new HashMap<>();

    // Adiciona cidade (vértice)
    public void adicionarCidade(String nome) {
        grafo.putIfAbsent(nome, new ArrayList<>());
    }

    // Adiciona ligação entre duas cidades (aresta)
    public void adicionarRota(String origem, String destino) {
        grafo.get(origem).add(destino);
        grafo.get(destino).add(origem);
    }

    // Busca em largura (BFS) para encontrar caminho mais curto
    public void buscarRota(String origem, String destino) {
        Queue<List<String>> fila = new LinkedList<>();
        Set<String> visitado = new HashSet<>();

        fila.add(Arrays.asList(origem));
        visitado.add(origem);

        while (!fila.isEmpty()) {
            List<String> caminho = fila.poll();
            String ultimaCidade = caminho.get(caminho.size() - 1);

            if (ultimaCidade.equals(destino)) {
                System.out.println("Rota encontrada: " + String.join(" -> ", caminho));
                return;
            }

            for (String vizinho : grafo.getOrDefault(ultimaCidade, new ArrayList<>())) {
                if (!visitado.contains(vizinho)) {
                    visitado.add(vizinho);
                    List<String> novoCaminho = new ArrayList<>(caminho);
                    novoCaminho.add(vizinho);
                    fila.add(novoCaminho);
                }
            }
        }

        System.out.println("Não existe rota entre " + origem + " e " + destino + ".");
    }

    public static void main(String[] args) {
        SistemaRotas mapa = new SistemaRotas();

        // Adiciona cidades
        mapa.adicionarCidade("São Paulo");
        mapa.adicionarCidade("Campinas");
        mapa.adicionarCidade("Rio de Janeiro");
        mapa.adicionarCidade("Belo Horizonte");
        mapa.adicionarCidade("Curitiba");

        // Adiciona rotas
        mapa.adicionarRota("São Paulo", "Campinas");
        mapa.adicionarRota("São Paulo", "Rio de Janeiro");
        mapa.adicionarRota("Campinas", "Belo Horizonte");
        mapa.adicionarRota("Rio de Janeiro", "Curitiba");

        Scanner sc = new Scanner(System.in);
        System.out.println("=== SISTEMA DE ROTAS ===");
        System.out.print("Digite a cidade de origem: ");
        String origem = sc.nextLine();
        System.out.print("Digite a cidade de destino: ");
        String destino = sc.nextLine();

        mapa.buscarRota(origem, destino);
        sc.close();
    }
}
