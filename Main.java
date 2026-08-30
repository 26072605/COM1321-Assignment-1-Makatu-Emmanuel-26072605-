public class Main {
    public static void main(String[] args) {
        Products product = new Products();
        
        // Show the initial welcome screen
        product.DisplayWelcome();
        
        // Keep running until user wants to exit
        while (true) {
            // Display menu and get user choice
            product.DisplayMenu();
            
            // Ask if user wants to continue
            if (!product.AskToContinue()) {
                product.ExitApplication();
                break;
            }
        }
    }
}