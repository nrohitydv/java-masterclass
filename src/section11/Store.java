package section11;

import java.util.ArrayList;

record OrderItem(int qty,ProductForSale product){}
public class Store {
    private static ArrayList<ProductForSale> storeProduct=new ArrayList<>();
    public static void main(String[] args) {
        storeProduct.add(new ArtObject("papermap","this is the map made of cardboardd paper",145));
        storeProduct.add(new ArtObject("pen","this is pen specially designed to look unique",56));
        storeProduct.add(new ArtObject("painting","this is the painting made by famous painter noor jahan",56000));
        storeProduct.add(new Furniture("table","this is pure hand craft furniture",5500));
        storeProduct.add(new Furniture("chair","this is the chair design having comport and no back pain",15000));
        storeProduct.add(new Furniture("bed","this is the king size bed for couple",25999));
        listProducts();
        System.out.println("\norder1");
        var order1=new ArrayList<OrderItem>();
        addItemToOrder(order1,2,1);
        addItemToOrder(order1,3,0);
        printOoder(order1);
        System.out.println("\norder2");
        var order2=new ArrayList<OrderItem>();
        addItemToOrder(order2,2,3);
        addItemToOrder(order2,3,4);
        addItemToOrder(order2,1,5);
        printOoder(order2);

    }
    public  static void listProducts(){
    for(var item:storeProduct){
        System.out.println("_".repeat(30));
        item.showDetails();
    }

    }
    public static void addItemToOrder(ArrayList<OrderItem> order,int qty,int orderIndex){
        order.add(new OrderItem(qty,storeProduct.get(orderIndex)));
    }
    public static void printOoder(ArrayList<OrderItem> order){
        double total=0;
        for(var item:order){
            item.product().printedPriceItem(item.qty());
            total+=item.product().getSalesPrice(item.qty());

        }
        System.out.printf("Total price = %6.2f %n ",total);
    }
}
