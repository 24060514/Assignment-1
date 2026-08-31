import java.util.Scanner;
public class Products
{
    // both objects are set be final cos they will never change
    private final Scanner input = new Scanner(System.in);
    private final ReportData[] products = new ReportData[50];// stores less than 51 products

    //static field used by all created objects
    private static int productNo;

    //working methods below
    //exiting method
    boolean exitApplication()
    {
        System.out.print("Enter (1) to launch menu or any other key to exit ");
        boolean exit = !input.nextLine().equals("1");
        return exit;
    }
    void showMenu()
    {
        boolean exit = false;
        //do-while to loop the menu until user calls an exit method
        do
        {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new product");
            System.out.println("(2) Search for a product");
            System.out.println("(3) Update a product");
            System.out.println("(4) Delete a product");
            System.out.println("(5) Print Report");
            System.out.println("(6) Exit Application");
            String set = input.nextLine();

            switch(set)
            {
                case "1" -> captureProduct();
                case "2" -> searchProduct();
                case "3" -> updateProduct();
                case "4" -> deleteProduct();
                case "5" -> printReport();
                case "6" -> exit = true;
                default -> System.out.println("Invalid input!!!");
            }
            if(!set.equals("6"))
                exit = exitApplication();
        }while(!exit);
    }

    //method that captures the product's details
    void captureProduct()
    {
        String code, name, supplier, warranty, category;
        double price;
        int stockLevel;

        System.out.println("\nCAPTURE A NEW PRODUCT");
        System.out.println("*************************");
        System.out.print("Enter the product code: ");
        code = input.nextLine();
        System.out.print("Enter the product name: ");
        name = input.nextLine();

        //do-while until the category is set
        do
        {
            System.out.println("Select the product category:");
            System.out.println("(1) Desktop Computer ");
            System.out.println("(2) Laptop ");
            System.out.println("(3) Tablet ");
            System.out.println("(4) Printer ");
            System.out.println("(5) Gaming Console ");
            String set = input.nextLine();

            switch(set)
            {
                case "1" -> category = "Desktop Computer";
                case "2" -> category = "Laptop";
                case "3" -> category = "Tablet";
                case "4" -> category = "Printer";
                case "5" -> category = "Gaming Console";
                default -> category = "unknown";
            }
        }while(category.equals("unknown"));

        System.out.print("Indicate the product warranty. Enter (1) for 6 months or any other key for 2 years. ");
        warranty = input.nextLine().equals("1")? "6 months" : "2 years";

        System.out.print("Enter the price for " + name + " >> ");
        price = input.nextDouble();

        System.out.print("Enter the stock level for " + name + " >> ");
        stockLevel = input.nextInt();
        input.nextLine(); //clears the buffer after entering numbers

        System.out.print("Enter the supplier for " + name + " >> "); 
        supplier = input.nextLine();

        ReportData product = new ReportData(code, name, category, warranty, price, stockLevel, supplier);

        //call the saving method to add the product in the array
        saveProduct(product);
    }

    // saving method
    void saveProduct(ReportData product)
    {
        products[productNo] = product;
        System.out.println("Product details has been saved successfully!!!");
        productNo++;
    }

    //method searches the product in the array and return its index or -1 if it does not exits
    int productIndex()
    {
        System.out.print("Enter the product code: ");
        String code = input.nextLine();
        for(int i = 0; i < productNo; i++)
            if(code.equals(products[i].getCode())) 
                return i;
        System.out.println("The product cannot be located. Invalid Product");
        return -1;
    }

    //method that displays the product details
    void searchProduct()
    {
        int product = productIndex();
        if (product == -1) return; // return since there is no product to display
        products[product].getObject();
    }

    //method to update product
    void updateProduct()
    {
        int product = productIndex();
        if (product == -1) return; // closes cos the product is not found

        //modify the following in the product
        String warranty, set;
        double price;
        int stockLevel;

        System.out.print("Update the warranty? (y) Yes, (n) No ");
        set = input.nextLine().toLowerCase();
        if(set.equals("y") || set.equals("yes"))
        {
            System.out.print("Indicate the new product warranty. Enter (1) for 6 months or any other key for 2 years. ");
            warranty = input.nextLine();
            warranty = (warranty.equals("1"))? "6 months": "2 years";
            products[product].setWarranty(warranty);
        }

        System.out.print("Update the product price? (y) Yes, (n) No ");
        set = input.nextLine().toLowerCase();
        if(set.equals("y") || set.equals("yes"))
        {
            System.out.print("Enter the new price for " + products[product].getName() + " >> ");
            price = input.nextDouble();
            products[product].setPrice(price);
            input.nextLine(); //clears buffer
        }

        System.out.print("Update the stock level? (y) Yes, (n) No ");
        set = input.nextLine().toLowerCase();
        if(set.equals("y") || set.equals("yes"))
        {
            System.out.print("Enter the new stock level for " + products[product].getName() + " >> ");
            stockLevel = input.nextInt();
            input.nextLine();
            products[product].setStockLevel(stockLevel);
        }

        System.out.println("Product details has been updated successfully!!!");
    }

    // removing an existing product in the array method
    void deleteProduct()
    {
        int product = productIndex();
        if (product == -1) return; // returns cos there is no product to delete

        System.out.print("Are you sure you want to delete the product? (y) Yes, (n) No ");
        String set = input.nextLine().toLowerCase();
        if(set.equals("y") || set.equals("yes"))
        {
            products[product] = null;
            productNo--;
            System.out.println("The products has been successfully removed from the list!!!");
        }
        else
            System.out.println("Product cannot be located. Invalid input");
    }

    //display all products in the array in a form of a report
    void printReport()
    {
        if(productNo == 0) 
        {
            System.out.println("There are no products in the store");
            return;
        }

        double productSumValue = 0;
        int productNumb = 0, productSum = 0;
        System.out.println("PRODUCT REPORT");
        System.out.println("=============================================================");
        for(ReportData product: products)
        {
            if(++productNumb > productNo) break;
            System.out.println("PRODUCT " + (productNumb));
            System.out.println("-------------------------------------------------------------");
            System.out.println("PRODUCT CODE>>         " + product.getCode());
            System.out.println("PRODUCT NAME>>         " + product.getName());
            System.out.println("PRODUCT WARRANTY>>     " + product.getWarranty());
            System.out.println("PRODUCT CATEGORY>>     " + product.getCategory());
            System.out.println("PRODUCT PRICE>>        " + product.getPrice());
            System.out.println("PRODUCT STOCK LEVEL>>  " + product.getStockLevel());
            System.out.println("PRODUCT SUPPLIER>>     " + product.getSupplier());
            System.out.println("-------------------------------------------------------------");
            productSum += product.getStockLevel();
            productSumValue += (product.getPrice() * product.getStockLevel());
        }
        double average = productSumValue/productSum;
        System.out.println("=============================================================");
        System.out.println("TOTAL PRODUCT COUNT:    " + productSum);
        System.out.println("TOTAL PRODUCT VALUE:   R" + productSumValue);
        System.out.println("AVERAGE PRODUCT VALUE: R" + average);
    }
}