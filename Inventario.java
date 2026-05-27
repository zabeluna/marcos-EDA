import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Sistema de Inventário utilizando HashMap
 * 
 * Conceitos aplicados:
 * - Armazenamento por chave (ID do item)
 * - Acesso O(1) médio via HashMap
 * - Organização de estrutura de dados encapsulada
 * - Manipulação de inventário em memória
 */
public class Inventario {

    // =========================================================
    // Classe interna que representa cada item do inventário
    // =========================================================
    static class Item {
        private final String id;
        private final String nome;
        private int quantidade;

        public Item(String id, String nome, int quantidade) {
            this.id = id;
            this.nome = nome;
            this.quantidade = quantidade;
        }

        public String getId()          { return id; }
        public String getNome()        { return nome; }
        public int    getQuantidade()  { return quantidade; }

        public void adicionarQuantidade(int qtd) {
            this.quantidade += qtd;
        }

        public void removerQuantidade(int qtd) {
            this.quantidade -= qtd;
        }

        @Override
        public String toString() {
            return String.format("| %-8s | %-20s | %5d |", id, nome, quantidade);
        }
    }

    // =========================================================
    // Estrutura principal: HashMap<ID, Item>
    // Chave  → ID único do item (String)
    // Valor  → objeto Item com nome e quantidade
    // =========================================================
    private final HashMap<String, Item> mapa;

    public Inventario() {
        this.mapa = new HashMap<>();
    }

    // ---------------------------------------------------------
    // 1. ADICIONAR ITEM
    //    - Se já existir: atualiza quantidade
    //    - Se não existir: cria novo registro
    // ---------------------------------------------------------
    public void adicionarItem(String id, String nome, int quantidade) {
        if (quantidade <= 0) {
            System.out.println("  [ERRO] Quantidade deve ser positiva.");
            return;
        }

        if (mapa.containsKey(id)) {
            // Item já existe → atualiza quantidade
            Item item = mapa.get(id);
            item.adicionarQuantidade(quantidade);
            System.out.printf("  [OK] Item existente atualizado: %s (+%d → total: %d)%n",
                    item.getNome(), quantidade, item.getQuantidade());
        } else {
            // Item não existe → cria novo registro
            Item novoItem = new Item(id, nome, quantidade);
            mapa.put(id, novoItem);
            System.out.printf("  [OK] Novo item adicionado: [%s] %s (qtd: %d)%n",
                    id, nome, quantidade);
        }
    }

    // ---------------------------------------------------------
    // 2. CONSULTAR ITEM
    //    - Por ID  → acesso direto O(1) no HashMap
    //    - Por nome → varredura O(n) nos valores
    // ---------------------------------------------------------
    public void consultarPorId(String id) {
        Item item = mapa.get(id);          // acesso direto pela chave
        if (item != null) {
            System.out.println("  [ENCONTRADO] " + item);
        } else {
            System.out.printf("  [NÃO ENCONTRADO] Nenhum item com ID '%s'.%n", id);
        }
    }

    public void consultarPorNome(String nome) {
        boolean encontrou = false;
        for (Item item : mapa.values()) {
            if (item.getNome().equalsIgnoreCase(nome)) {
                System.out.println("  [ENCONTRADO] " + item);
                encontrou = true;
                break;
            }
        }
        if (!encontrou) {
            System.out.printf("  [NÃO ENCONTRADO] Nenhum item com nome '%s'.%n", nome);
        }
    }

    // ---------------------------------------------------------
    // 3. EXIBIR INVENTÁRIO
    //    Lista todos os itens armazenados
    // ---------------------------------------------------------
    public void exibirInventario() {
        if (mapa.isEmpty()) {
            System.out.println("  O inventário está vazio.");
            return;
        }

        String linha = "+----------+----------------------+-------+";
        System.out.println(linha);
        System.out.println("| ID       | Nome                 | Qtd   |");
        System.out.println(linha);

        for (Item item : mapa.values()) {
            System.out.println(item);
        }

        System.out.println(linha);
        System.out.printf("  Total de itens distintos: %d%n", mapa.size());
    }

    // ---------------------------------------------------------
    // 4. REMOVER ITEM
    //    - Quantidade específica → diminui o contador
    //    - Quantidade >= estoque ou 0 → remove o item
    // ---------------------------------------------------------
    public void removerItem(String id, int quantidade) {
        Item item = mapa.get(id);
        if (item == null) {
            System.out.printf("  [ERRO] Item com ID '%s' não encontrado.%n", id);
            return;
        }

        if (quantidade <= 0 || quantidade >= item.getQuantidade()) {
            // Remove o item completamente
            mapa.remove(id);
            System.out.printf("  [OK] Item '%s' removido completamente do inventário.%n",
                    item.getNome());
        } else {
            // Remove apenas a quantidade informada
            item.removerQuantidade(quantidade);
            System.out.printf("  [OK] Removido %d de '%s' (restante: %d).%n",
                    quantidade, item.getNome(), item.getQuantidade());
        }
    }

    // =========================================================
    // MAIN — demonstração interativa via terminal
    // =========================================================
    public static void main(String[] args) {
        Inventario inv = new Inventario();
        Scanner sc    = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║      SISTEMA DE INVENTÁRIO — HashMap ║");
        System.out.println("╚══════════════════════════════════════╝");

        // Dados de demonstração pré-carregados
        System.out.println("\n» Carregando itens de demonstração...");
        inv.adicionarItem("P001", "Espada de Ferro",   3);
        inv.adicionarItem("P002", "Poção de Vida",    10);
        inv.adicionarItem("P003", "Escudo de Madeira", 1);
        inv.adicionarItem("P004", "Flecha",           50);
        inv.adicionarItem("P001", "Espada de Ferro",   2); // atualiza existente

        boolean rodando = true;
        while (rodando) {
            System.out.println("\n──────────────────────────────────────");
            System.out.println(" MENU");
            System.out.println("  1 - Adicionar item");
            System.out.println("  2 - Consultar por ID");
            System.out.println("  3 - Consultar por nome");
            System.out.println("  4 - Exibir inventário");
            System.out.println("  5 - Remover item");
            System.out.println("  0 - Sair");
            System.out.print("Opção: ");

            String opcao = sc.nextLine().trim();
            System.out.println();

            switch (opcao) {
                case "1":
                    System.out.print("  ID do item  : "); String nId   = sc.nextLine().trim();
                    System.out.print("  Nome        : "); String nNome = sc.nextLine().trim();
                    System.out.print("  Quantidade  : "); int nQtd = Integer.parseInt(sc.nextLine().trim());
                    inv.adicionarItem(nId, nNome, nQtd);
                    break;

                case "2":
                    System.out.print("  ID a buscar : "); String bId = sc.nextLine().trim();
                    inv.consultarPorId(bId);
                    break;

                case "3":
                    System.out.print("  Nome a buscar : "); String bNome = sc.nextLine().trim();
                    inv.consultarPorNome(bNome);
                    break;

                case "4":
                    inv.exibirInventario();
                    break;

                case "5":
                    System.out.print("  ID do item  : "); String rId  = sc.nextLine().trim();
                    System.out.print("  Quantidade (0 = remover tudo): "); int rQtd = Integer.parseInt(sc.nextLine().trim());
                    inv.removerItem(rId, rQtd);
                    break;

                case "0":
                    rodando = false;
                    System.out.println("  Encerrando sistema. Até mais!");
                    break;

                default:
                    System.out.println("  [AVISO] Opção inválida.");
            }
        }

        sc.close();
    }
}
