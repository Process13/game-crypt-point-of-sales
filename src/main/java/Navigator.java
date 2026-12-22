import java.util.HashMap;
import java.util.Scanner;
// import CustomerController
// import ShopController
// import RentalController
// import BookingController

public class Navigator {
    Scanner scanner;
    // ShopController shopController;
    // RentalController rentalController;
    // BookingController bookingController;

    public Navigator(
            Scanner scanner //,
            // ShopController shopController,
            // RentalController rentalController,
            // BookingController bookingController
    ) {
        this.scanner = scanner;
        // this.shopController = shopController;
        // this.rentalController = rentalController;
        // this.bookingController = bookingController;
    }

    public void mainMenu() {
        boolean doContinue = true;
        while (doContinue) {
            displayMainMenu();
            IO.print("Val: ");
            int userSelection = Integer.parseInt(scanner.nextLine());
            IO.println();

            switch (userSelection) {
                case 1:
                    IO.println("Placeholder: shopController.showStockList()"); // shopController.showStockList();
                    break;
                case 2:
                    IO.println("Placeholder: shopController.buy()"); // shopController.buy();
                    break;
                case 3:
                    IO.println("Placeholder: rentalController.rent()"); // rentalController.rent();
                    break;
                case 4:
                    IO.println("Placeholder: rentalController.return()"); // rentalController.return();
                    break;
                case 5:
                    IO.println("Placeholder: bookingController.bookTable()"); // bookingController.bookTable();
                    break;
                case 6:
                    IO.println("Placeholder: bookingController.returnTable()"); // bookingController.returnTable();
                    break;
                case 7:
                    IO.println("Placeholder: customerController.register()"); // customerController.register();
                    break;
                case 8:
                    exitPrompt();
                    break;
            }
        }
    }

    private void displayMainMenu() {
        IO.println("Gör ditt val genom att knappa in respektive siffra:");
        IO.println(
                "1. Visa produktlista" + "\n" +
                "2. Registrera ett köp" + "\n" +
                "3. Registrera uthyrning" + "\n" +
                "4. Återlämna uthyrning" + "\n" +
                "5. Boka spelbord" + "\n" +
                "6. Lämna tillbaka spelbord" + "\n" +
                "7. Registrera ny kund" + "\n" +
                "8. Avsluta programmet" + "\n"
        );
    }

    private void exitPrompt() {
        IO.print("Är du säker på att du vill stänga programmet? j/n: ");

        String userConfirmation = scanner.nextLine().trim().toLowerCase();
        if (userConfirmation.equals("j") || userConfirmation.equals("ja")) {
            IO.println("Hejdå, välkommen åter!");
            System.exit(0);
        }
    }
}
