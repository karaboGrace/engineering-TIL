
import java.util.ArrayList;
import java.util.Scanner;

public class PrintingUserInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> persons = new ArrayList<>();

        
        
        while(true){
            String input = scanner.nextLine();
            if(input.equals("")){
                break;
            }
            persons.add(input);
        }
        persons.stream()
            .forEach(name -> System.out.println(name));
    }
    
}
