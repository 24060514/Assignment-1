public class ReportData
{
    //fields that will not be modified ever
    private final String code;
    private final String name;
    private final String category;
    private final String supplier;

    //fields that can be changed or modified 
    private String warranty;
    private double price;
    private int stockLevel;

    public ReportData( String code, String name, String category,
        String warranty, double price, int stockLevel, String supplier)
    {
        this.code = code;
        this.name = name;
        this.category = category;
        this.warranty = warranty;
        this.price = price;
        this.stockLevel = stockLevel;
        this.supplier = supplier;
    }

    //setters
    void setWarranty(String warranty)
    {
        this.warranty = warranty;
    }
    void setPrice(double price)
    {
        this.price = price;
    }
    void setStockLevel(int stockLevel)
    {
        this.stockLevel = stockLevel;
    }

    //getters
    String getCode()
    {
        return code;
    }
    String getName()
    {
        return name;
    }
    String getCategory()
    {
        return category;
    }
    String getWarranty()
    {
        return warranty;
    }
    double getPrice()
    {
        return price;
    }
    int getStockLevel()
    {
        return stockLevel;
    }
    String getSupplier()
    {
        return supplier;
    }

    //object getter method is specified its access to be used by other classes
    public void getObject()
    {
        System.out.println("*******************************************************");
        System.out.println("PRODUCT SEARCH RESULTS");
        System.out.println("*******************************************************");
        System.out.println("PRODUCT CODE:            " + code);
        System.out.println("PRODUCT NAME:            " + name);
        System.out.println("PRODUCT WARRANTY:        " + warranty);
        System.out.println("PRODUCT CATEGORY:        " + category);
        System.out.println("PRODUCT PRICE:           " + price);
        System.out.println("PRODUCT STOCK LEVELS:    " + stockLevel);
        System.out.println("PRODUCT SUPPLIER:        " + supplier);
        System.out.println("*******************************************************");
    }
 }