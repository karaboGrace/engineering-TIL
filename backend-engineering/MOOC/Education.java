
/**
 *
 * @author E6420
 */
public enum Education {
    PHD("Doctoral degree"), 
    MA("Masters degree"), 
    BA("Bachelors degree"),
    HS("High School diploma");
    
    private String level;        // object reference variable

    private Education(String level) { // constructor
        this.level = level;
    }
    public String getLevel() {
        return this.level;
    }
}
