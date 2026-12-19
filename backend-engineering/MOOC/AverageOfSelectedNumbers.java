
import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfSelectedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String>inputs = new ArrayList<>();
        System.out.println("Input numbers, type \"end\" to stop.");
        while(true){
            String input = scanner.nextLine();
            if(input.equals("end")){
                break;
            }else{
                inputs.add(input);           
            }    
        }
        
        double nAverage = inputs.stream()
            .mapToInt(s -> Integer.valueOf(s))
            .filter(number -> number <0)
            .average()
            .orElse(0.0);
        double pAverage = inputs.stream()
            .mapToInt(s -> Integer.valueOf(s))
            .filter(number -> number >0)
            .average()
            .orElse(0.0);
        
        System.out.println("Print the average of the negative numbers or the positive numbers? (n/p)");
        String num = scanner.nextLine();
        if(num.equals("p")){
            System.out.println("average of the positive numbers: " +pAverage);
        }else if(num.equals("n")){
            System.out.println("average of the negative numbers: " +nAverage);
        }

    

    }
}
