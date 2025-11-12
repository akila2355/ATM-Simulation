import java.util.*;

public class ATMServer {
    private static Map<String, Integer> accounts = new HashMap<>();
    private static Map<String, String> pins = new HashMap<>();

    public static void main(String[] args) {
        accounts.put("12345", 5000);
        pins.put("12345", "9999");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Number: ");
        String acc = sc.nextLine();
        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (pins.containsKey(acc) && pins.get(acc).equals(pin)) {
            System.out.println("Login successful!");
            boolean running = true;
            while (running) {
                System.out.println("\n1. Check Balance\n2. Deposit\n3. Withdraw\n4. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> System.out.println("Balance: ₹" + accounts.get(acc));
                    case 2 -> {
                        System.out.print("Enter deposit amount: ");
                        int dep = sc.nextInt();
                        accounts.put(acc, accounts.get(acc) + dep);
                        System.out.println("₹" + dep + " deposited!");
                    }
                    case 3 -> {
                        System.out.print("Enter withdrawal amount: ");
                        int wd = sc.nextInt();
                        if (wd <= accounts.get(acc)) {
                            accounts.put(acc, accounts.get(acc) - wd);
                            System.out.println("₹" + wd + " withdrawn!");
                        } else System.out.println("Insufficient balance!");
                    }
                    case 4 -> running = false;
                    default -> System.out.println("Invalid choice!");
                }
            }
        } else {
            System.out.println("Invalid account or PIN!");
        }
        sc.close();
    }
}
