
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author E6420
 */
public class Warehouse {
    private Map<String, Integer> products;
    private Map<String, Integer> stocks;
    
    public Warehouse(){
        this.products = new HashMap<>();
        this.stocks = new HashMap<>();
    }
    
    public void addProduct(String product, int price, int stock){
        this.products.put(product, price);
        this.stocks.put(product, stock);
        
    }
    public int price(String product){
        if (!this.products.containsKey(product)) {
            return -99;
        }
        return this.products.get(product);
    }
    
    public int stock(String product){
        if (!this.stocks.containsKey(product)) {
            return 0;
        }
        return this.stocks.get(product);
    }
    public boolean take(String product){
        if (!this.stocks.containsKey(product)) {
            return false;
        }
        int currentStock = this.stocks.get(product);
        if (currentStock > 0) {
            this.stocks.put(product, currentStock - 1);
            return true;
        }

        return false;
        
    }
}
