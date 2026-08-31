public class Main
{
    public static void main(String []args)
    {
        Products product = new Products();
        System.out.println("\nBRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("**************************************");

        if(!product.exitApplication())
            product.showMenu();
    }    
}
