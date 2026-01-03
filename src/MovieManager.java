import java.util.ArrayList;

public class MovieManager<T> {
    private ArrayList<T> movies = new ArrayList<>();

    public void add(T movie) {
        movies.add(movie);
    }

    public void remove(int index) {
        movies.remove(index);
    }

    public ArrayList<T> getAll() {
        return movies;
    }

    public boolean isEmpty() {
        return movies.isEmpty();
    }
}
