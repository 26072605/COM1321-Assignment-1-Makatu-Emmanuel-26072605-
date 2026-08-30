import java.util.Scanner;

public class Products {
    // Array to store up to 20 products
    private ReportData[] productsDatabase = new ReportData[20];
    // Counter to track how many products are currently stored
    private int itemCounter = 0;
    // Scanner for reading user input
    private Scanner inputReader = new Scanner(System.in);
    // control the main loop
    private boolean appActive = true;

    // Shows the welcome screen when application starts
    public void DisplayWelcome() {
        System.out.println("\nBRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("**************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String userResponse = inputReader.nextLine();
        
        if (!userResponse.equals("1")) {
            appActive = false;
            ExitApplication();
        }
    }

    // Checks if user wants to continue using the application
    public boolean AskToContinue() {
        System.out.println("\nEnter (1) to launch menu or any other key to exit");
        String userResponse = inputReader.nextLine();
        if (userResponse.equals("1")) {
            return true;
        }
        else {
            appActive = false;
            return false;
        }
    }

    // Displays the main menu options
    public void DisplayMenu() {
        if (!appActive) {
            return;
        }
        
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new product.");
        System.out.println("(2) Search for a product.");
        System.out.println("(3) Update a product.");
        System.out.println("(4) Delete a product.");
        System.out.println("(5) Print report.");
        System.out.println("(6) Exit Application.");
        
        System.out.print(">> ");
        String menuChoice = inputReader.nextLine();

        // Process user's menu selection using switch
        switch (menuChoice) {
            case "1":
                CaptureProduct();
                break;
            case "2":
                SearchProduct();
                break;
            case "3":
                UpdateProduct();
                break;
            case "4":
                DeleteProduct();
                break;
            case "5":
                PrintReport();
                break;
            case "6":
                appActive = false;
                ExitApplication();
                break;
            default:
                System.out.println("Invalid selection!!!");
        }
    }

    // Collects all product information from the user
    public void CaptureProduct() {
        // Check if array is full
        if (itemCounter >= 20) {
            System.out.println("Cannot add more products. Maximum capacity of 20 products reached!");
            return;
        }
        
        System.out.println("\nCAPTURED A NEW PRODUCT");
        System.out.println("**************************");
        
        // Get unique product identifier
        System.out.print("Enter the product code: ");
        String productCode = inputReader.nextLine();

        // Get product description
        System.out.print("Enter the product name: ");
        String productName = inputReader.nextLine();

        // Present category options until valid selection is made
        String productCategory = "Not Selected!";
        boolean categoryValid = false;
        while (!categoryValid) {
            System.out.println("Select the product category:");
            System.out.println("1) Desktop Computer");
            System.out.println("2) Laptop");
            System.out.println("3) Tablet");
            System.out.println("4) Printer");
            System.out.println("5) Gaming Console");
            System.out.print("\nProduct Category >> ");
            String categoryChoice = inputReader.nextLine();

            // Using switch for category selection
            switch (categoryChoice) {
                case "1":
                    productCategory = "Desktop Computer";
                    categoryValid = true;
                    break;
                case "2":
                    productCategory = "Laptop";
                    categoryValid = true;
                    break;
                case "3":
                    productCategory = "Tablet";
                    categoryValid = true;
                    break;
                case "4":
                    productCategory = "Printer";
                    categoryValid = true;
                    break;
                case "5":
                    productCategory = "Gaming Console";
                    categoryValid = true;
                    break;
                default:
                    // Invalid choice, loop continues
                    break;
            }
        }

        // Warranty selection with default option
        System.out.print("Indicate the product warranty. Enter (1) for 6 months or any other key for 2 years: ");
        String warrantySelection = inputReader.nextLine();
        String productWarranty = warrantySelection.equals("1") ? "6 months" : "2 years";

        // Financial and inventory information
        System.out.print("Enter the price for " + productName + " >> ");
        double productPrice = Double.parseDouble(inputReader.nextLine());

        System.out.print("Enter the stock level for " + productName + " >> ");
        int stockQuantity = Integer.parseInt(inputReader.nextLine());

        // Supplier details
        System.out.print("Enter the supplier for " + productName + " >> ");
        String productSupplier = inputReader.nextLine();

        // Create and store the new product
        ReportData newProduct = new ReportData(productCode, productName, productCategory, productWarranty, productPrice, stockQuantity, productSupplier);
        SaveProduct(newProduct);
        System.out.println("Product details has been saved successfully!!!");
    }

    // Adds a product to the array
    public void SaveProduct(ReportData product) {
        if (itemCounter < 20) {
            productsDatabase[itemCounter] = product;
            itemCounter++;
        }
    }

    // Finds and displays a product by its code
    public void SearchProduct() {
        System.out.print("Please enter the product code to search: ");
        String searchQuery = inputReader.nextLine();

        // Scan through all products to find a match
        ReportData matchedProduct = null;
        for (int position = 0; position < itemCounter; position++) {
            ReportData currentItem = productsDatabase[position];
            if (currentItem.getCode().equalsIgnoreCase(searchQuery)) {
                matchedProduct = currentItem;
                break; // Exit loop once found
            }
        }

        // Display results or error message
        if (matchedProduct != null) {
            System.out.println("*****************************************************");
            System.out.println("PRODUCT SEARCH RESULTS");
            System.out.println("*****************************************************");
            System.out.println("PRODUCT CODE:           " + matchedProduct.getCode());
            System.out.println("PRODUCT NAME:           " + matchedProduct.getName());
            System.out.println("PRODUCT CATEGORY:       " + matchedProduct.getCategory());
            System.out.println("PRODUCT WARRANTY:       " + matchedProduct.getWarranty());
            System.out.println("PRODUCT PRICE:          R " + (int)matchedProduct.getPrice());
            System.out.println("PRODUCT STOCK LEVELS:   " + matchedProduct.getStockLevel());
            System.out.println("PRODUCT SUPPLIER:       " + matchedProduct.getSupplier());
            System.out.println("*****************************************************");
        } 
        else {
            System.out.println("The product cannot be located.");
        }
    }

    // Allows user to modify existing product details
    public void UpdateProduct() {
        System.out.print("Please enter the product code to update: ");
        String updateQuery = inputReader.nextLine();

        // Locate the product to update
        ReportData targetProduct = null;
        ReportData currentItem;
        for (int position = 0; position < productsDatabase.length; position++) {
            currentItem = productsDatabase[position];
            if (currentItem.getCode().equalsIgnoreCase(updateQuery)) {
                targetProduct = currentItem;
                break;
            }
        }

        if (targetProduct != null) {
            // Offer warranty update
            System.out.print("Update the warranty? (y) Yes, (n) No ");
            String warrantyUpdate = inputReader.nextLine();
            if (warrantyUpdate.equalsIgnoreCase("y")) {
                System.out.print("Enter (1) for 6 months or any other key for 2 years: ");
                String newWarrantySelection = inputReader.nextLine();
                if (newWarrantySelection.equals("1")) {
                    targetProduct.setWarranty("6 months");
                }
                else {
                    targetProduct.setWarranty("2 years");
                }
            }

            // Offer price adjustment
            System.out.print("Update the product price? (y) Yes, (n) No ");
            String priceUpdate = inputReader.nextLine();
            if (priceUpdate.equalsIgnoreCase("y")) {
                System.out.print("Enter the new price for " + targetProduct.getName() + " >> ");
                double newPrice = Double.parseDouble(inputReader.nextLine());
                targetProduct.setPrice(newPrice);
            }

            // Offer stock level modification
            System.out.print("Update the stock level? (y) Yes, (n) No ");
            String stockUpdate = inputReader.nextLine();
            if (stockUpdate.equalsIgnoreCase("y")) {
                System.out.print("Enter the new stock level for " + targetProduct.getName() + " >> ");
                int newStock = Integer.parseInt(inputReader.nextLine());
                targetProduct.setStockLevel(newStock);
            }

            System.out.println("Product details has been updated successfully!!!");
        } 
        else {
            System.out.println("The product cannot be located.");
        }
    }

    // Removes a product from the system after confirmation
    public void DeleteProduct() {
        System.out.print("Please enter the product code to delete: ");
        String deleteQuery = inputReader.nextLine();

        // Find the product marked for deletion
        ReportData productToRemove = null;
        int removeIndex = -1;
        for (int position = 0; position < itemCounter; position++) {
            ReportData currentItem = productsDatabase[position];
            if (currentItem.getCode().equalsIgnoreCase(deleteQuery)) {
                productToRemove = currentItem;
                removeIndex = position;
                break;
            }
        }

        if (productToRemove != null) {
            // Get user confirmation before deleting
            System.out.print("Are you sure you want to delete product " + deleteQuery + "? (y) Yes, (n) No ");
            String confirmation = inputReader.nextLine();
            if (confirmation.equalsIgnoreCase("y")) {
                // Shift all products after the deleted one to the left
                for (int position = removeIndex; position < itemCounter - 1; position++) {
                    productsDatabase[position] = productsDatabase[position + 1];
                }
                // Set the last element to null and decrease count
                productsDatabase[itemCounter - 1] = null;
                itemCounter--;
                System.out.println("Product successfully deleted.");
            } 
            else {
                System.out.println("Product deletion has been aborted by user.");
            }
        } 
        else {
            System.out.println("The product cannot be located.");
        }
    }

    // Generates a summary report of all products in the system
    public void PrintReport() {
        if (itemCounter == 0) {
            System.out.println("\nNo products in the system to display.");
            return;
        }
        
        System.out.println("\nPRODUCT REPORT");
        System.out.println("==========================================================================");

        double totalValue = 0;
        // Iterate through all products and display each one
        for (int position = 0; position < itemCounter; position++) {
            ReportData currentItem = productsDatabase[position];
            System.out.println("PRODUCT " + (position + 1));
            System.out.println("--------------------------------------------------------------------------");
            System.out.println("PRODUCT CODE:           " + currentItem.getCode());
            System.out.println("PRODUCT NAME:           " + currentItem.getName());
            System.out.println("PRODUCT CATEGORY:       " + currentItem.getCategory());
            System.out.println("PRODUCT WARRANTY:       " + currentItem.getWarranty());
            System.out.println("PRODUCT PRICE:          " + currentItem.getPrice());
            System.out.println("PRODUCT LEVEL:          " + currentItem.getStockLevel());
            System.out.println("PRODUCT SUPPLIER:       " + currentItem.getSupplier());
            System.out.println("--------------------------------------------------------------------------");

            totalValue += currentItem.getPrice();
        }

        // Calculate summary statistics
        double averageValue = 0;
        if (itemCounter > 0) {
            averageValue = totalValue / itemCounter;
        }

        // Display the report summary
        System.out.println("==========================================================================");
        System.out.println("TOTAL PRODUCT COUNT:      " + itemCounter);
        System.out.println("TOTAL PRODUCT VALUE:      R " + totalValue);
        System.out.println("AVERAGE PRODUCT VALUE:    R " + Math.round(averageValue));
        System.out.println("==========================================================================");
    }

    // Ends the application with a farewell message
    public void ExitApplication() {
        System.out.println("Thank you for using Bright Future Technologies Application. Goodbye!");
    }
}