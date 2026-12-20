
import java.util.ArrayList;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class PositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        // test your method here
        list.add(-3);
        list.add(0);
        list.add(4);
        list.add(7);

        System.out.println(positive(list));
        

    }
    public static List<Integer> positive(List<Integer> numbers){
        return numbers.stream()
        .filter(value -> value > 0)
        .collect(Collectors.toList());
    }

}
