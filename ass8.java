import java.util.*;

public class ass8 {
    static class Movie {
        String title, genre;
        double rating;
        int year;
        Movie(String t, String g, double r, int y) { title=t; genre=g; rating=r; year=y; }
        void show() { System.out.printf("%-15s %-10s %4.1f %d%n", title, genre, rating, year); }
    }
    public static void main(String[] args) {
        List<Movie> movies = new ArrayList<>(Arrays.asList(
            new Movie("Inception", "SciFi", 8.8, 2010),
            new Movie("Interstellar", "SciFi", 8.7, 2014),
            new Movie("Coco", "Animation", 8.4, 2017),
            new Movie("Up", "Animation", 8.3, 2009)));
        System.out.println("Sorted by rating (high to low):");
        movies.sort(Comparator.comparingDouble((Movie m) -> m.rating).reversed());
        for (Movie m : movies) m.show();
        System.out.println("Sorted by year (old to new):");
        movies.sort(Comparator.comparingInt(m -> m.year));
        for (Movie m : movies) m.show();
        Scanner sc = new Scanner(System.in);
        System.out.print("Genre to filter (SciFi/Animation): ");
        String genre = sc.nextLine();
        for (Movie m : movies) if (m.genre.equalsIgnoreCase(genre)) m.show();
        Map<String, Movie> best = new LinkedHashMap<>();
        for (Movie m : movies)
            if (!best.containsKey(m.genre) || m.rating > best.get(m.genre).rating)
                best.put(m.genre, m);
        System.out.println("Highest rated in each genre:");
        for (Movie m : best.values()) m.show();
    }
}

/*
ASSIGNMENT 8 - MOVIE RATING ANALYZER
Run: javac ass8.java && java ass8
1. Movie objects store title, genre, rating and year (sample data included).
2. ArrayList stores movies; sort uses Comparator to compare rating or year.
3. reversed() makes rating order descending. Year is sorted ascending.
4. equalsIgnoreCase filters by genre regardless of letter case.
5. Map<String, Movie> stores one best movie per genre; replace when rating is higher.
6. printf formats columns: %-15s is left-aligned text, %4.1f has one decimal.
Try genre SciFi. Highest in SciFi = Inception; Animation = Coco (sample ratings).
*/
