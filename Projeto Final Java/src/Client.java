public class Client extends Entity implements Validatable {
private final String name;
private final String email;


public Client(int id, String name, String email) {
        super(id);
        this.name = name;
        this.email = email;
        validate();
    }


    @Override
    public void validate() {
        if (name == null || name.trim().isEmpty()) throw new ValidationException("Nome do cliente é obrigatório");
        if (email == null || email.trim().isEmpty()) throw new ValidationException("Email do cliente é obrigatório");
        if (!email.contains("@")) throw new ValidationException("Email inválido");
    }


    @Override
        public String toString() {
        return String.format("Client{id=%d, name='%s', email='%s'}", id, name, email);
    }
}