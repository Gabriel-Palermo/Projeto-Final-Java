import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static final String CLIENT_FILE = "clientes.json";
    private static final String PRODUCT_FILE = "produtos.json";
    private final Gson gson = new Gson();

    public List<Client> carregarClientes() {
        try (FileReader reader = new FileReader(CLIENT_FILE)) {
            Type listType = new TypeToken<ArrayList<Client>>() {}.getType();
            List<Client> clientes = gson.fromJson(reader, listType);
            return clientes != null ? clientes : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public void salvarClientes(List<Client> clientes) {
        try (FileWriter writer = new FileWriter(CLIENT_FILE)) {
            gson.toJson(clientes, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Product> carregarProdutos() {
        try (FileReader reader = new FileReader(PRODUCT_FILE)) {
            Type listType = new TypeToken<ArrayList<Product>>() {}.getType();
            List<Product> produtos = gson.fromJson(reader, listType);
            return produtos != null ? produtos : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public void salvarProdutos(List<Product> produtos) {
        try (FileWriter writer = new FileWriter(PRODUCT_FILE)) {
            gson.toJson(produtos, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
