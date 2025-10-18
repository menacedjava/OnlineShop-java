import java.util.List;

public interface ShopBase {
    void showAllProducts();
    Product findProductByName(String name);
    void addProduct(Product p);
    void removeProduct(int id);
    List<User> getUserList();
}
