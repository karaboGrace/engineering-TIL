/**
 *
 * @author E6420
 */
public class Cat extends Animal implements NoiseCapable{
    public Cat(){
        this("Cat");
    }
    public Cat(String name){
        super(name);
    }
    public void purr(){
        System.out.println(this.getName()+" purrs");
    }
    public void makeNoise(){
        purr();
    }
}
