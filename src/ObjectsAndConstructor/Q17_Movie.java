package ObjectsAndConstructor;
class Movie {
    String title, director;
    String[] actors;
    String[] reviews = new String[10];
    int count;
    Movie(String title, String director, String[] actors) {
        this.title = title;
        this.director = director;
        this.actors = actors;
    }
    void addReview(String review) {
        if (count < reviews.length) reviews[count++] = review;
        else System.out.println("Review collection is full.");
    }
    String[] getReviews() {
        String[] result = new String[count];
        for (int i = 0; i < count; i++) result[i] = reviews[i];
        return result;
    }
}
public class Q17_Movie {
    public static void main(String[] args) {
        Movie movie = new Movie("Sample Movie", "Director A", new String[]{"Actor A", "Actor B"});
        movie.addReview("Great story.");
        movie.addReview("Excellent acting.");
        System.out.println("Title: " + movie.title);
        System.out.println("Director: " + movie.director);
        System.out.println("Actors: " + String.join(", ", movie.actors));
        System.out.println("Reviews:");
        for (String review : movie.getReviews()) System.out.println(review);
    }
}
