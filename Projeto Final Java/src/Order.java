import java.util.ArrayList;
import java.util.List;


public class Order extends Entity {
private final Client client;
private final List<OrderItem> items = new ArrayList<>();
private volatile OrderStatus status;


    public Order(int id, Client client) {
        super(id);
        if (client == null) throw new ValidationException("Cliente obrigatório no pedido");
        this.client = client;
        this.status = OrderStatus.ABERTO;
    }


    public void addItem(OrderItem item) {
        items.add(item);
    }


    public double total() {
        double t = 0;
        for (OrderItem i : items) t += i.subtotal();
        return t;
    }


    public List<OrderItem> getItems() { return List.copyOf(items); }


    public Client getClient() { return client; }


    public synchronized OrderStatus getStatus() { return status; }


    public synchronized void setStatus(OrderStatus status) { this.status = status; }


    @Override
        public String toString() {
        return String.format("Order{id=%d, client=%s, status=%s, total=%.2f, items=%s}", id, client, status, total(), items);
    }
}