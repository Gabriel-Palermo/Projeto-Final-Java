public class Product extends Entity implements Validatable {
private final String name;
private final double price;
private final Category category;

public Product(int id, String name, double price, Category category) {
    super(id);
        this.name = name;
        this.price = price;
        this.category = category;
        validate();
    }

    @Override
    public void validate() {
        if (name == null || name.trim().isEmpty()) throw new ValidationException("Nome do produto é obrigatório");
        if (price <= 0) throw new ValidationException("Preço deve ser positivo");
        if (category == null) throw new ValidationException("Categoria é obrigatória");
    }

    public double getPrice() { return price; }

        @Override
        public String toString() {
        return String.format("Product{id=%d, name='%s', price=%.2f, category=%s}", id, name, price, category);
    }
}