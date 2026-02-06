import java.util.Scanner;

public class Menu1 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    listAsianCuisines();
                    break;
                case 2:
                    listEuropeanCuisines();
                    break;
                case 3:
                    listAmericanCuisines();
                    break;
                case 4:
                    listMexicanCuisines();
                    break;
                case 5:
                    listIndianCuisines();
                    break;
                case 6:
                    System.out.println("\nThank you for using the Restaurant Menu! Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid choice. Please try again.\n");
            }
        }
        scanner.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("\n========== RESTAURANT CUISINES MENU ==========");
        System.out.println("1. Asian Cuisines");
        System.out.println("2. European Cuisines");
        System.out.println("3. American Cuisines");
        System.out.println("4. Mexican Cuisines");
        System.out.println("5. Indian Cuisines");
        System.out.println("6. Exit");
        System.out.print("Enter your choice (1-6): ");
    }
    
    private static void listAsianCuisines() {
        System.out.println("\n--- Asian Cuisines ---");
        System.out.println("- Chinese");
        System.out.println("- Japanese");
        System.out.println("- Thai");
        System.out.println("- Vietnamese");
        System.out.println("- Korean");
    }
    
    private static void listEuropeanCuisines() {
        System.out.println("\n--- European Cuisines ---");
        System.out.println("- Italian");
        System.out.println("- French");
        System.out.println("- Spanish");
        System.out.println("- Greek");
        System.out.println("- German");
    }
    
    private static void listAmericanCuisines() {
        System.out.println("\n--- American Cuisines ---");
        System.out.println("- Burger & BBQ");
        System.out.println("- Steakhouse");
        System.out.println("- Cajun & Creole");
        System.out.println("- Southern");
        System.out.println("- New England Seafood");
    }
    
    private static void listMexicanCuisines() {
        System.out.println("\n--- Mexican Cuisines ---");
        System.out.println("- Authentic Mexican");
        System.out.println("- Tex-Mex");
        System.out.println("- Tacos & Burritos");
        System.out.println("- Ceviches");
        System.out.println("- Regional Mexican");
    }
    
    private static void listIndianCuisines() {
        System.out.println("\n--- Indian Cuisines ---");
        System.out.println("- North Indian");
        System.out.println("- South Indian");
        System.out.println("- Tandoori");
        System.out.println("- Biryani");
        System.out.println("- Kerala Cuisine");
    }
}
