/**
 *
 * @author E6420
 */
public class Hideout<T> {
    private T hidden;
    public Hideout(){
        this.hidden = null;
    }
    
    public void putIntoHideout(T toHide){
        this.hidden = toHide;
    }
    public T takeFromHideout(){
        T current = this.hidden; 
        this.hidden = null;
        return current;
    }
    public boolean isInHideout(){
        if(this.hidden!= null){
            return true;
        }
        return false;
    }
}
