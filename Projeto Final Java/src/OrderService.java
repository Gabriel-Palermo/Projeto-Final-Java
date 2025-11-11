import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

public class OrderService {
    private final Map<Integer, Client> clients = new ConcurrentHashMap<>();
    private final Map<Integer, Product> products = new ConcurrentHashMap<>();
    private final Map<Integer, Order> orders = new ConcurrentHashMap<>();
    private final BlockingQueue<Order> queue = new LinkedBlockingQueue<>();
    private final OrderProcessor processor;
    private Thread processorThread;

    private static final String CLIENTS_FILE = "clients.json";
    private static final String PRODUCTS_FILE = "products.json";
    private static final String ORDERS_FILE = "orders.json";


    public OrderService() {
        processor = new OrderProcessor(queue, 3000); // 3s por pedido
        startProcessor();
    }


    public void startProcessor() {
        processorThread = new Thread(processor, "OrderProcessor");
        processorThread.setDaemon(true);
        processorThread.start();
    }


    public void stopProcessor() {
        processor.stop();
        processorThread.interrupt();
    }


    // CRUD clients
    public void addClient(Client c) { clients.put(c.getId(), c); }
    public Map<Integer, Client> listClients() { return clients; }


    // products
    public void addProduct(Product p) { products.put(p.getId(), p); }
    public Map<Integer, Product> listProducts() { return products; }


    // orders
    public void addOrder(Order o) {
        o.setStatus(OrderStatus.FILA);
        orders.put(o.getId(), o);
        queue.offer(o);
    }


    public Map<Integer, Order> listOrders() { return orders; }

    public Service() {
        Type clientType = new TypeToken<Map<Integer, Client>>() {}.getType();
        Type productType = new TypeToken<Map<Integer, Product>>() {}.getType();
        Type orderType = new TypeToken<Map<Integer, Order>>() {}.getType();

        Map<Integer, Client> loadedClients = DataManager.loadFromFile(CLIENTS_FILE, clientType);
        Map<Integer, Product> loadedProducts = DataManager.loadFromFile(PRODUCTS_FILE, productType);
        Map<Integer, Order> loadedOrders = DataManager.loadFromFile(ORDERS_FILE, orderType);

        if (loadedClients != null) clients.putAll(loadedClients);
        if (loadedProducts != null) products.putAll(loadedProducts);
        if (loadedOrders != null) orders.putAll(loadedOrders);

        startProcessor();
    }

}