import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class LiteracyComparison {

    public static void main(String[] args) {

        List<LiteracyRate> literacyRate = new ArrayList<>();
    try {
        Files.lines(Paths.get("literacy.csv"))
        .map(row -> row.split(","))
        .map(parts -> new LiteracyRate(parts[3].trim(), Integer.parseInt(parts[4].trim()), parts[2].trim().replace(" (%)", ""), Double.parseDouble(parts[5].trim())))
        .forEach(rate -> literacyRate.add(rate));

        literacyRate.sort((first, seond) -> 
            Double.compare(first.getLiteracyPercentage(), seond.getLiteracyPercentage()));
            literacyRate.forEach(System.out :: println);
    }catch (Exception e) {
    System.out.println("Error: " + e.getMessage());

    }
    
    }
}
