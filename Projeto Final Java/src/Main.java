import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final OrderService svc = new OrderService();
    private static int clientIdSeq = 1;
    private static int productIdSeq = 1;
    private static int orderIdSeq = 1;

    private static DataManager dataManager = new DataManager();

    public static void main(String[] args) {

        // Carregar dados salvos
        List<Client> clientesSalvos = dataManager.carregarClientes();
        List<Product> produtosSalvos = dataManager.carregarProdutos();

        for (Client c : clientesSalvos) svc.addClient(c);
        for (Product p : produtosSalvos) svc.addProduct(p);

        System.out.println("Dados carregados: " + clientesSalvos.size() + " clientes, " + produtosSalvos.size() + " produtos.");

        boolean exit = false;
        while (!exit) {
            printMenu();
            String opt = scanner.nextLine();
            try {
                switch (opt) {
                    case "1":
                        createClient();
                        break;
                    case "2":
                        createProduct();
                        break;
                    case "3":
                        createOrder();
                        break;
                    case "4":
                        listClients();
                        break;
                    case "5":
                        listProducts();
                        break;
                    case "6":
                        listOrders();
                        break;
                    case "0":
                        exit = true;
                        break;
                    default:
                        System.out.println("❌ Opção inválida!");
                }
            } catch (ValidationException ve) {
                System.out.println("⚠️ Erro: " + ve.getMessage());
            } catch (Exception e) {
                System.out.println("❗ Erro inesperado: " + e.getMessage());
            }
        }

        // Encerra a thread de processamento
        svc.stopProcessor();

        // Salva tudo antes de sair
        dataManager.salvarClientes(List.copyOf(svc.listClients().values()));
        dataManager.salvarProdutos(List.copyOf(svc.listProducts().values()));

        System.out.println("\n💾 Dados salvos com sucesso!");
        System.out.println("👋 Aplicação encerrada. Até logo!");
    }

    private static void printMenu() {
        System.out.println("\n========= SISTEMA DE GESTÃO DE PEDIDOS =========");
        System.out.println("1️⃣  - Cadastrar Cliente");
        System.out.println("2️⃣  - Cadastrar Produto");
        System.out.println("3️⃣  - Criar Pedido");
        System.out.println("4️⃣  - Listar Clientes");
        System.out.println("5️⃣  - Listar Produtos");
        System.out.println("6️⃣  - Listar Pedidos");
        System.out.println("0️⃣  - Sair");
        System.out.println("=================================================");
        System.out.print("👉 Escolha uma opção: ");
    }

    private static void createClient() {
        System.out.print("\n🧍 Nome do cliente: ");
        String name = scanner.nextLine();
        System.out.print("📧 E-mail: ");
        String email = scanner.nextLine();

        Client c = new Client(clientIdSeq++, name, email);
        svc.addClient(c);

        // Salvar após cadastro
        dataManager.salvarClientes(List.copyOf(svc.listClients().values()));

        System.out.println("✅ Cliente cadastrado com sucesso!");
    }

    private static void createProduct() {
        System.out.print("\n📦 Nome do produto: ");
        String name = scanner.nextLine();
        System.out.print("💲 Preço: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("🏷️ Categoria (ALIMENTOS, ELETRONICOS, LIVROS): ");
        Category category = Category.valueOf(scanner.nextLine().trim().toUpperCase());

        Product p = new Product(productIdSeq++, name, price, category);
        svc.addProduct(p);

        // Salvar após cadastro
        dataManager.salvarProdutos(List.copyOf(svc.listProducts().values()));

        System.out.println("✅ Produto cadastrado com sucesso!");
    }

    private static void createOrder() {
        System.out.print("\n🧾 ID do cliente: ");
        int clientId = Integer.parseInt(scanner.nextLine());
        Client client = svc.listClients().get(clientId);

        if (client == null) {
            System.out.println("❌ Cliente não encontrado!");
            return;
        }

        Order order = new Order(orderIdSeq++, client);
        while (true) {
            System.out.print("➡️  ID do produto (ou 'f' para finalizar): ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("f")) break;

            int productId = Integer.parseInt(input);
            Product product = svc.listProducts().get(productId);
            if (product == null) {
                System.out.println("❌ Produto não encontrado!");
                continue;
            }

            System.out.print("🔢 Quantidade: ");
            int quantity = Integer.parseInt(scanner.nextLine());
            order.addItem(new OrderItem(product, quantity));
            System.out.println("✅ Item adicionado!");
        }

        if (order.getItems().isEmpty()) {
            System.out.println("⚠️ Nenhum item adicionado. Pedido cancelado.");
            return;
        }

        svc.addOrder(order);
        System.out.println("\n🕒 Pedido criado! Adicionado à fila de processamento (ID " + order.getId() + ")");
    }

    private static void listClients() {
        Map<Integer, Client> map = svc.listClients();
        if (map.isEmpty()) {
            System.out.println("\n❌ Nenhum cliente cadastrado.");
        } else {
            System.out.println("\n=== 🧍 CLIENTES CADASTRADOS ===");
            map.values().forEach(System.out::println);
        }
    }

    private static void listProducts() {
        Map<Integer, Product> map = svc.listProducts();
        if (map.isEmpty()) {
            System.out.println("\n❌ Nenhum produto cadastrado.");
        } else {
            System.out.println("\n=== 📦 PRODUTOS CADASTRADOS ===");
            map.values().forEach(System.out::println);
        }
    }

    private static void listOrders() {
        Map<Integer, Order> map = svc.listOrders();
        if (map.isEmpty()) {
            System.out.println("\n❌ Nenhum pedido encontrado.");
        } else {
            System.out.println("\n========= 📋 LISTA DE PEDIDOS =========");
            for (Order o : map.values()) {
                System.out.println("🧾 Pedido #" + o.getId());
                System.out.println("👤 Cliente: " + o.getClient().getName());
                System.out.println("📌 Status: " + o.getStatus());
                System.out.println("🛒 Itens:");

                for (OrderItem item : o.getItems()) {
                    System.out.printf("   - %s | Qtde: %d | Subtotal: R$ %.2f%n",
                            item.getProduct().getName(),
                            item.getQuantity(),
                            item.subtotal());
                }

                System.out.printf("💰 TOTAL: R$ %.2f%n", o.total());
                System.out.println("------------------------------------------");
            }
        }
    }
}