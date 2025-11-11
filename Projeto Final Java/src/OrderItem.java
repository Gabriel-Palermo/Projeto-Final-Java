public class OrderItem {
private final Product product;
private final int quantity;


public OrderItem(Product product, int quantity) {
        if (product == null) throw new ValidationException("Produto do item não pode ser nulo");
        if (quantity <= 0) throw new ValidationException("Quantidade deve ser positiva");
        this.product = product;
        this.quantity = quantity;
    }


    public double subtotal() {
        return product.getPrice() * quantity;
    }


    @Override
        public String toString() {
        return String.format("OrderItem{product=%s, quantity=%d, subtotal=%.2f}", product, quantity, subtotal());
    }
}