import java.util.Scanner;

public class StringOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== STRING OPERATIONS =====");
            System.out.println("1. Extract Substring");
            System.out.println("2. Split a Sentence");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {

                case 1:
                    // Extract Substring
                    System.out.print("Enter a string: ");
                    String str = sc.nextLine();

                    System.out.print("Enter starting index: ");
                    int start = sc.nextInt();

                    System.out.print("Enter ending index: ");
                    int end = sc.nextInt();
                    sc.nextLine();

                    // Validation using control statement
                    if (start >= 0 && end <= str.length() && start < end) {
                        String sub = str.substring(start, end);
                        System.out.println("Substring: " + sub);
                    } else {
                        System.out.println("Invalid indexes!");
                    }
                    break;

                case 2:
                    // Split Sentence
                    System.out.print("Enter a sentence: ");
                    String sentence = sc.nextLine();

                    String[] words = sentence.split(" ");

                    System.out.println("Words in the sentence:");
                    for (String word : words) {
                        System.out.println(word);
                    }
                    break;

                case 3:
                    System.out.println("Program Exited.");
                    break;

                default:
                    System.out.println("Invalid Choice! Please enter 1, 2, or 3.");
            }

        } while (choice != 3);

        sc.close();
    }
}