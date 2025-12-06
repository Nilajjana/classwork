import java.util.List;
import java.util.Arrays;

public class LargestNumberFinder {
    // Custom exception
    static class EmptyListException extends Exception {
        public EmptyListException(String message) {
            super(message);
        }
    }

    public static int findLargest(List<Integer> numbers) throws EmptyListException {
        if (numbers == null || numbers.isEmpty()) {
            throw new EmptyListException("Cannot find maximum in empty or null list");
        }
        
        int max = numbers.get(0);
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        // Test cases
        List<Integer> test1 = Arrays.asList(5, 2, 9, 1, 7);
        List<Integer> test2 = Arrays.asList();
        List<Integer> test3 = null;

        try {
            System.out.println("Largest in test1: " + findLargest(test1));
            System.out.println("Largest in test2: " + findLargest(test2));
        } catch (EmptyListException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            System.out.println("Largest in test3: " + findLargest(test3));
        } catch (EmptyListException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}