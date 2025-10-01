import java.util.*;

class EmptyException extends Exception {
    public EmptyException(String message) {
        super(message);
    }
}

public class first {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> arr = new ArrayList<>();
        boolean flag = true;

        while (flag) {
            System.out.println("\n1. Add a name");
            System.out.println("2. Remove a name");
            System.out.println("3. Display all names");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter name to add: ");
                    String addName = sc.nextLine();
                    add(addName, arr);
                    break;
                case 2:
                    System.out.print("Enter name to remove: ");
                    String removeName = sc.nextLine();
                    try {
                        remove(removeName, arr);
                    } catch (EmptyException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        display(arr);
                    } catch (EmptyException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    flag = false;
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid input. Try again.");
                    break;
            }
        }
        sc.close();
    }

    public static void add(String str, ArrayList<String> arr) {
        arr.add(str);
        System.out.println("Added name: " + str);
    }

    public static void remove(String str, ArrayList<String> arr) throws EmptyException {
        if (arr.size() == 0) {
            throw new EmptyException("Array is empty");
        }
        if (arr.remove(str)) {
            System.out.println("Removed name: " + str);
        } else {
            System.out.println("Name not found: " + str);
        }
    }

    public static void display(ArrayList<String> arr) throws EmptyException {
        if (arr.size() == 0) {
            throw new EmptyException("Array is empty");
        }
        Collections.sort(arr);
        System.out.println("Sorted names:");
        for (String name : arr) {
            System.out.println(name);
        }
    }
}
