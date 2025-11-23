import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        Movie newMOvie=new Adventure("Damaal");
//        newMOvie.watchMovie();
        Scanner s = new Scanner(System.in);
        while(true) {
            System.out.print("enter the type of movie you want:");
            String type = s.nextLine();
            if ("Qq".contains(type)) {
                break;
            }
            System.out.print("Enter the name of the movie you want:");
            String title = s.nextLine();
            Movie movie = Movie.getMovie(type, title);
            movie.watchMovie();


        }
    }
}
