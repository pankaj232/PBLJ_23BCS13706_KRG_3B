import java.util.*;

public class second {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        System.out.println("Enter numbers (type 'done' to finish):");

        while (true) {
            String input = sc.next();
            if (input.equalsIgnoreCase("done"))
                break;

            try {
                numbers.add(Integer.parseInt(input));
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input, please enter a valid integer.");
            }
        }

        if (numbers.isEmpty()) {
            System.out.println("Error: List is empty. Cannot calculate average.");
        } else {
            double sum = 0;
            for (int num : numbers)
                sum += num;
            double avg = sum / numbers.size();
            System.out.printf("Average: %.2f%n", avg);
        }
        sc.close();
    }
}
