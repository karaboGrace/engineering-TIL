
package application;

import java.util.Random;
/**
 *
 * @author E6420
 */
public class TemperatureSensor implements Sensor{
    private boolean on = false;
    private Random random;
    
    public TemperatureSensor() {
        this.on = false;
        this.random = new Random();
    }
    
    public boolean isOn(){
        return this.on;
    }
    public void setOn(){
        this.on = true;
     }
    public void setOff(){
        this.on = false;
    }    
    public int read(){
        if (!this.isOn()) {
            throw new IllegalArgumentException(
                    "Sensor must be on."
            );   
        }
        int num = this.random.nextInt(61) - 30;
        return num;
    }
}
