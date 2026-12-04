
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Warehouse {

    private Map<String, Integer> prices;
    private Map<String, Integer> stockBalance;

    public Warehouse() {
        this.prices = new HashMap<>();
        this.stockBalance = new HashMap<>();
    }

    public void addProduct(String product, int price, int stock) {
        this.prices.put(product, price);
        this.stockBalance.put(product, stock);
    }

    public int price(String product) {
        if (!this.prices.containsKey(product)) {
            return -99;
        }
        return this.prices.get(product);
    }

    public int stock(String product) {
        if (!this.stockBalance.containsKey(product)) {
            return 0;
        }
        return this.stockBalance.get(product);
    }

    public boolean take(String product) {
        if (!this.stockBalance.containsKey(product)) {
            return false;
        }

        if (this.stockBalance.get(product) <= 0) {
            return false;
        }

        this.stockBalance.put(
            product,
            this.stockBalance.get(product) - 1
        );
        return true;
    }

    public Set<String> products() {
        return this.prices.keySet();
    }
}
