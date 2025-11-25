public class Main {
    public static void main(String[] args) {
//        Item coke=new Item("coke",1.50,"drink");
//        coke.printItem();
//        coke.setSize("LARGE");
//        coke.printItem();
//        Burger burger=new Burger("regular",4.0);
//        burger.addTopping("cheese","bacon","mayo");
//        burger.printItem();
//        MealOrder firstOrder = new MealOrder("ham", "coke", "fries");
//        firstOrder.setDrinkSize("LARGE");
//        firstOrder.addBurgerTopping("cheese", "bacon", "salad");
//        firstOrder.printItemizedList();
        MealOrder deluxeBurger= new MealOrder("deluxe","coke","chilly potato");
        deluxeBurger.addBurgerTopping("cheese","bacon","green chilly","mayo","salad");
        deluxeBurger.setDrinkSize("large");
        deluxeBurger.printItemizedList();


//        Movie newMOvie=new Adventure("Damaal");
//        newMOvie.watchMovie();
//        Scanner s = new Scanner(System.in);
//        while(true) {
//            System.out.print("enter the type of movie you want:");
//            String type = s.nextLine();
//            if ("Qq".contains(type)) {
//                break;
//            }
//            System.out.print("Enter the name of the movie you want:");
//            String title = s.nextLine();
//            Movie movie = Movie.getMovie(type, title);
//            movie.watchMovie();
//
//
//        }
//    }

    }
}
