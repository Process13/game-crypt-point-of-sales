import java.util.Scanner;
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
            IO.print("Selection: ");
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
                    exitPrompt();
                    break;
            }
        }
    }

    private void displayMainMenu() {
        IO.println("Please make your selection by pressing the corresponding number:");
        IO.println(
                "1. Show product list" + "\n" +
                "2. Register a purchase" + "\n" +
                "3. Register a rental" + "\n" +
                "4. Return a rental" + "\n" +
                "5. Book gaming table" + "\n" +
                "6. Register a new customer" + "\n" +
                "7. Quit" + "\n"
        );
    }

    private void exitPrompt() {
        IO.print("Are you sure you want to exit? y/n: ");

        String userConfirmation = scanner.nextLine().trim().toLowerCase();
        if (userConfirmation.equals("y") || userConfirmation.equals("yes")) {
            IO.println("Bye, see you later!");
            System.exit(0);
        }
    }
}
