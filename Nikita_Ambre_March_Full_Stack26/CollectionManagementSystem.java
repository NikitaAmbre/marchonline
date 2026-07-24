import java.util.*;

public class CollectionManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();
        HashSet<String> set = new HashSet<>();
        HashMap<Integer, String> map = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== COLLECTION MANAGEMENT SYSTEM =====");
            System.out.println("1. List Operations");
            System.out.println("2. Set Operations");
            System.out.println("3. Map Operations");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // LIST OPERATIONS
                case 1:
                    System.out.println("\n--- List Operations ---");
                    System.out.println("1. Add");
                    System.out.println("2. Remove");
                    System.out.println("3. Display");
                    System.out.print("Enter choice: ");
                    int listChoice = sc.nextInt();
                    sc.nextLine();

                    try {
                        switch (listChoice) {
                            case 1:
                                System.out.print("Enter element: ");
                                list.add(sc.nextLine());
                                System.out.println("Element Added.");
                                break;

                            case 2:
                                System.out.print("Enter element to remove: ");
                                String remove = sc.nextLine();

                                if (list.remove(remove))
                                    System.out.println("Element Removed.");
                                else
                                    throw new Exception("Element not found!");

                                break;

                            case 3:
                                System.out.println("List Elements:");
                                System.out.println(list);
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                // SET OPERATIONS
                case 2:
                    System.out.println("\n--- Set Operations ---");
                    System.out.println("1. Add");
                    System.out.println("2. Remove");
                    System.out.println("3. Display");
                    System.out.print("Enter choice: ");
                    int setChoice = sc.nextInt();
                    sc.nextLine();

                    try {
                        switch (setChoice) {
                            case 1:
                                System.out.print("Enter element: ");
                                String element = sc.nextLine();

                                if (!set.add(element))
                                    throw new Exception("Duplicate element not allowed!");

                                System.out.println("Element Added.");
                                break;

                            case 2:
                                System.out.print("Enter element to remove: ");
                                String removeSet = sc.nextLine();

                                if (!set.remove(removeSet))
                                    throw new Exception("Element not found!");

                                System.out.println("Element Removed.");
                                break;

                            case 3:
                                System.out.println("Set Elements:");
                                System.out.println(set);
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                // MAP OPERATIONS
                case 3:
                    System.out.println("\n--- Map Operations ---");
                    System.out.println("1. Add");
                    System.out.println("2. Remove");
                    System.out.println("3. Display");
                    System.out.print("Enter choice: ");
                    int mapChoice = sc.nextInt();

                    try {
                        switch (mapChoice) {

                            case 1:
                                System.out.print("Enter Key (Integer): ");
                                int key = sc.nextInt();
                                sc.nextLine();

                                if (map.containsKey(key))
                                    throw new Exception("Duplicate Key!");

                                System.out.print("Enter Value: ");
                                String value = sc.nextLine();

                                map.put(key, value);
                                System.out.println("Entry Added.");
                                break;

                            case 2:
                                System.out.print("Enter Key to remove: ");
                                int removeKey = sc.nextInt();

                                if (map.remove(removeKey) == null)
                                    throw new Exception("Key not found!");

                                System.out.println("Entry Removed.");
                                break;

                            case 3:
                                System.out.println("Map Elements:");
                                System.out.println(map);
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Program Exited.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}