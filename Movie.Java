public class Movie {
    private String movieName;
    private String movieAttribute;

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getMovieAttribute() {
        return movieAttribute;
    }

    public void setMovieAttribute(String movieAttribute) {
        this.movieAttribute = movieAttribute;
    }

    public static void main(String[] args) {
        Movie movie1 = new Movie();
        movie1.setMovieName("Inception");
        movie1.setMovieAttribute("Sci-Fi");

        Movie movie2 = new Movie();
        movie2.setMovieName("The Godfather");
        movie2.setMovieAttribute("Crime");

        System.out.println("Movie 1: " + movie1.getMovieName() + " (" + movie1.getMovieAttribute() + ")");
        System.out.println("Movie 2: " + movie2.getMovieName() + " (" + movie2.getMovieAttribute() + ")");
    }
}

/*
To run this class, use the following commands in your terminal:

javac Movie.Java
java Movie
*/