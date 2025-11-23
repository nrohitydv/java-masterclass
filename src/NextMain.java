public class NextMain {
    public static void main(String[] args) {
        Movie movie=Movie.getMovie("C","Dhamaal");
        movie.watchMovie();

        Adventure jaws=(Adventure) Movie.getMovie("A","Jumanji");
        jaws.watchMovie();

        Object comedy=Movie.getMovie("S","Science Fiction");
        Comedy comedyMovies=(Comedy) comedy;
        comedyMovies.watchMovie();

        var airplane=Movie.getMovie("B","Airplane");
        airplane.watchMovie();

        var plane=new Comedy("Airplane");
        plane.watchMovie();

        Object unknownObject=Movie.getMovie("C","Star wars");
        if(unknownObject.getClass().getSimpleName() == "Comedy"){
            Comedy c=(Comedy) unknownObject;
            c.watchComedy();
        }else if(unknownObject instanceof Adventure){
            ((Adventure)unknownObject).watchAdventure();
        }else if(unknownObject instanceof ScienceFiction){
            ((ScienceFiction)unknownObject).watchScienceFiction();
        }
    }
}
