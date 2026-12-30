
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/**
 *
 * @author E6420
 */
public class Hand implements Comparable<Hand> {
    private List<Card> cards = new ArrayList<>();
    
    public Hand() { 
        this.cards = new ArrayList<>(); 
    }
    public void add(Card card){
        this.cards.add(card);
    }
    public void print(){
        Iterator<Card> iterator = this.cards.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
    public void sort(){
        Collections.sort(this.cards);
    }
    @Override
    public int compareTo(Hand other) {
        int thisSum = this.cards.stream()
                .mapToInt(Card::getValue)
                .sum();
        int otherSum = other.cards.stream()
                .mapToInt(Card::getValue)
                .sum();

        return Integer.compare(thisSum, otherSum);
    }
    public void sortBySuit() {
        Collections.sort(this.cards, new BySuitInValueOrder());
    }
}
