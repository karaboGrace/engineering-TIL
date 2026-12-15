
import java.util.ArrayList;
/**
 *
 * @author E6420
 */
public class Box implements Packable{
    private double capacity;
    private ArrayList<Packable> items;
    
    public Box(double capacity){
        this.capacity = capacity;
        this.items = new ArrayList<>();
    }
    public void add(Packable item) {
        if (this.weight() + item.weight() <= this.capacity) {
            this.items.add(item);
        }
    }
    
    @Override
    public double weight(){
        double totalWeight = 0.0;
        for (Packable item : this.items) {
            totalWeight += item.weight();
        }
        return totalWeight;
    }
    @Override
    public String toString (){
        
        return "Box: " + this.items.size() + " items, total weight " + this.weight() + " kg";
    
    }
}
