import java.util.*;
import java.util.stream.*;

public class Lab_52_55_StreamApiOperations {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 25, 10, 40, 55, 70, 25, 90);

        // Stream Pipeline: distinct, filter, sorted, skip, limit, map
        List<Integer> processed = numbers.stream()
                .distinct()                  // Remove duplicates
                .filter(n -> n > 20)         // Keep > 20
                .sorted()                    // Sort ascending
                .skip(1)                     // Skip first element
                .limit(3)                    // Take next 3 elements
                .map(n -> n * 2)             // Multiply each by 2
                .collect(Collectors.toList());

        System.out.println("Processed List: " + processed);

        // Terminal Operations
        long count = numbers.stream().filter(n -> n > 30).count();
        int min = numbers.stream().min(Integer::compare).get();
        int max = numbers.stream().max(Integer::compare).get();
        int first = numbers.stream().findFirst().get();
        boolean hasAbove80 = numbers.stream().anyMatch(n -> n > 80);
        int sumStream = numbers.stream().reduce(0, (a, b) -> a + b);

        System.out.println("Count > 30: " + count);
        System.out.println("Min: " + min + " | Max: " + max + " | First: " + first);
        System.out.println("Any > 80? " + hasAbove80);
        System.out.println("Sum (Stream reduce): " + sumStream);

        // Comparison with conventional loop
        int sumLoop = 0;
        for (int n : numbers) {
            sumLoop += n;
        }
        System.out.println("Sum (Normal Loop):   " + sumLoop);
    }
}
