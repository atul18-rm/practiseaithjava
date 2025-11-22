
import java.util.List;
import java.util.Arrays;

public class FindClosestToValue_40 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 22, 33, 39); // ✅ corrected osList → asList
        int targetValue = 30;

        // ✅ Stream with min comparator
        int closestValue = numbers.stream()
                .min((n1, n2) -> Integer.compare(
                        Math.abs(n1 - targetValue),
                        Math.abs(n2 - targetValue)
                ))
                .orElse(0);

        // ✅ fixed string concatenation
        System.out.println("Closest Value: " + closestValue);
    }
}


