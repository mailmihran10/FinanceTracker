import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void saveTransaction(String category, double amount){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("transactions.csv", true))){
            writer.write(category +","+amount);
            writer.newLine();
            System.out.println("Saved to file: "+ category+" ("+amount+" TK)");
        } catch (IOException e) {
            System.out.println("Error saving to file: "+e.getMessage());
        }
    }
    public static void loadTransactions(){
        ArrayList<Transaction> memoryStorage = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("transactions.csv"))) {
            String line;

            System.out.println("\n--- Current Balance Sheet ---");
            while ((line = reader.readLine()) != null){
                String[] data = line.split(",");
                String category = data[0];
                double amount = Double.parseDouble(data[1]);

                Transaction t = new Transaction(category, amount);

                memoryStorage.add(t);
            }
        } catch (IOException e){
            System.out.println("\nNo existing data file found yet");
            return;
        }

        System.out.println("\n Loading Objects From Memory ");
        double totalBalance = 0;

        for (int i = 0; i < memoryStorage.size(); i++) {
            Transaction currentTransaction = memoryStorage.get(i);

            System.out.println("Object "+(i+1)+" -> Category: "+currentTransaction.getCategory() +" | Amount: "+currentTransaction.getAmount()+" TK");
            totalBalance += currentTransaction.getAmount();
        }
        System.out.println("---------");
        System.out.println("Calculated Total Balance: "+totalBalance+" TK\n");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("====================================");
            System.out.println("      PERSONAL FINANCE TRACKER      ");
            System.out.println("====================================");
            System.out.println("1. Add a New Transaction");
            System.out.println("2. View All Transactions & Balance");
            System.out.println("3. Exit App");
            System.out.println("====================================");
            System.out.print("Enter your choice (1-3): ");

            int choice = sc.nextInt();

            switch (choice){
                case 1:
                    sc.nextLine();
                    System.out.println("Enter Transaction category: ");
                    String inputCategory = sc.nextLine();

                    System.out.println("Enter Transaction Amount (use negative for expenses): ");
                    double inputAmount = sc.nextDouble();
                    saveTransaction(inputCategory,inputAmount);

                    System.out.println("\nTransaction logged perfectly!\n");
                    break;
                case 2:
                    loadTransactions();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
