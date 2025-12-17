package section11;

public class Furniture extends ProductForSale{

    public Furniture(String type, String description, double price) {
        super(type, description, price);
    }

    @Override
    public void showDetails() {
        System.out.println("This " + type + " is a manufactured in lalan and co.");
        System.out.printf("The price of the piece is %6.2f%n",price);
        System.out.println(description);

    }
}
