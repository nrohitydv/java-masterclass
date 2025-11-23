public class Movie {
    private String title;

    public Movie(String title) {
        this.title = title;
    }



    public void watchMovie() {
        String instanceType=this.getClass().getSimpleName();
        System.out.println(title + " is a "+ instanceType + " movie" );

    }
    public static Movie getMovie(String type,String title) {
        return switch (type.toUpperCase().charAt(0)){
            case 'A' -> new Adventure(title);
            case 'C' -> new Comedy(title);
            case 'S' -> new ScienceFiction(title);
            default -> new Movie(title);
        };
    }
}
class Adventure extends Movie {
    public Adventure(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie();
        System.out.printf("..%s%n".repeat(3),"it is a adventure movie","songs are best","background are best");
    }
    public void watchAdventure() {
        System.out.println("watching adventure");
    }

}
class Comedy extends Movie {
    public Comedy(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie();
        System.out.printf("..%s%n".repeat(3),"it is a comedy movie","songs are best","caracter are best");
    }
    public void watchComedy() {
        System.out.println("watching comedy");
    }
}
class ScienceFiction extends Movie {
    public ScienceFiction(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie();
        System.out.printf("..%s%n".repeat(3),"it is a science movie","background are best","is teaches something");
    }
    public void watchScienceFiction() {
        System.out.println("watching science fiction");
    }
}
