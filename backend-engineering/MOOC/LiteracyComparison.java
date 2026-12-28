import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LiteracyComparison {

    public static void main(String[] args) {
        List<String> rows = new ArrayList<>();

        try {
            Files.lines(Paths.get("literacy.csv"))
                    .filter(line -> line.split(",").length >= 6)
                    .forEach(rows::add);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        rows.stream()
                .sorted(Comparator.comparingDouble(line -> {
                    String[] parts = line.split(",");
                    return Double.parseDouble(parts[5].trim());
                }))
                .map(line -> {
                    String[] parts = line.split(",");
                    String gender = parts[2].replace("(%)", "").trim();
                    return parts[3].trim() + " (" + parts[4].trim() + "), " + gender + ", " + parts[5].trim();
                })
                .forEach(System.out::println);
    }
}