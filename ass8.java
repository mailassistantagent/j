
import java.util.*;

public class ass8 {

    static class Movie {
        String title, genre;
        double rating;
        int year;

        Movie(String title, String genre, double rating, int year) {
            this.title = title;
            this.genre = genre;
            this.rating = rating;
            this.year = year;
        }

        void display() {
            System.out.printf("%-15s %-10s %.1f %d%n",
                              title, genre, rating, year);
        }
    }

    public static void main(String[] args) {

        ArrayList<Movie> list = new ArrayList<>();

        list.add(new Movie("Inception", "Action", 8.8, 2010));
        list.add(new Movie("Interstellar", "SciFi", 8.7, 2014));
        list.add(new Movie("Dark Knight", "Action", 9.0, 2008));
        list.add(new Movie("Avatar", "SciFi", 7.9, 2009));

        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n1.Sort Rating 2.Sort Year");
            System.out.println("3.Filter Genre 4.Best Movies 5.Exit");
            ch = sc.nextInt();

            switch(ch) {

                case 1:
                    list.sort((a, b) ->
                        Double.compare(b.rating, a.rating));

                    for(Movie m : list)
                        m.display();
                    break;

                case 2:
                    list.sort(Comparator.comparingInt(m -> m.year));

                    for(Movie m : list)
                        m.display();
                    break;

                case 3:
                    System.out.println("Enter genre:");
                    String g = sc.next();

                    for(Movie m : list) {
                        if(m.genre.equalsIgnoreCase(g))
                            m.display();
                    }
                    break;

                case 4:
                    HashMap<String, Movie> best = new HashMap<>();

                    for(Movie m : list) {
                        if(!best.containsKey(m.genre) ||
                            m.rating > best.get(m.genre).rating) {

                            best.put(m.genre, m);
                        }
                    }

                    for(Movie m : best.values())
                        m.display();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(ch != 5);

        sc.close();
    }
}




















































































































































































































































































































/*
====================================================
    ASSIGNMENT 8 - ONLINE MOVIE RATING ANALYZER
====================================================

AIM:
Develop a Movie Analyzer using Collections to:
1. Store movie title, genre, rating and year.
2. Sort movies by rating or year.
3. Filter movies by genre.
4. Find the highest-rated movie in every genre.
5. Display results using formatted output.

================== 1. COLLECTIONS ===================

Java Collections Framework provides classes and
interfaces for storing and manipulating objects.

List  -> Ordered collection, allows duplicates.
Set   -> Collection without duplicate elements.
Queue -> Collection for processing elements.
Map   -> Stores key-value pairs.

Examples:

List<String> list = new ArrayList<>();
Set<String> set = new HashSet<>();
Map<String, Integer> map = new HashMap<>();

Collection is an interface.
Collections is a utility class.
Map is a separate interface in the framework.

This assignment uses:
ArrayList -> Store and sort Movie objects.
HashMap   -> Store the best movie for each genre.

================== 2. MOVIE CLASS ==================

static class Movie {
    String title, genre;
    double rating;
    int year;

    Movie(String title, String genre,
          double rating, int year) {

        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.year = year;
    }
}

Class:
Blueprint defining data and methods.

Object:
Instance of a class.

Constructor:
Initializes object properties.

this:
Refers to the current object.

Creating a Movie object:

Movie m = new Movie("Inception", "Action", 8.8, 2010);

Accessing properties:

m.title
m.genre
m.rating
m.year

================== 3. ARRAYLIST AND GENERICS ========

ArrayList<Movie> list = new ArrayList<>();

ArrayList is a dynamically resizable collection.

<Movie> is a generic type parameter specifying
that the list stores Movie objects.

Generics provide compile-time type safety.

Important methods:

list.add(m);      // Add movie
list.get(0);      // Access first movie
list.remove(0);   // Remove first movie
list.size();      // Number of movies
list.isEmpty();   // Check whether empty
list.clear();     // Remove all movies

Array vs ArrayList:

Array:
Fixed size, uses arr.length.

ArrayList:
Dynamic size, uses list.size().

ArrayList stores references to Movie objects.

================== 4. ADDING MOVIES =================

list.add(new Movie("Inception", "Action", 8.8, 2010));

Equivalent to:

Movie m = new Movie("Inception", "Action", 8.8, 2010);
list.add(m);

The constructor initializes the object.
add() stores its reference in the ArrayList.

================== 5. LAMBDA EXPRESSIONS ============

A lambda expression is a concise implementation
of a functional interface.

Syntax:

parameter -> expression

(a, b) -> expression

Examples:

m -> m.year
m -> m.rating
m -> m.genre.equalsIgnoreCase("Action")

Here, m represents an individual Movie object.

Lambda expressions were introduced in Java 8.

================== 6. COMPARATOR ====================

Comparator defines custom ordering of objects.

Syntax:

Comparator<Movie> c =
    (a, b) -> Double.compare(a.rating, b.rating);

Comparator returns:

Negative -> a appears before b.
Zero     -> Both are equal in ordering.
Positive -> a appears after b.

Double.compare(8.0, 9.0) -> Negative
Double.compare(9.0, 9.0) -> Zero
Double.compare(9.0, 8.0) -> Positive

Comparator can compare objects using different
properties such as rating, year or title.

================== 7. SORTING BY RATING =============

Ascending order:

list.sort((a, b) ->
    Double.compare(a.rating, b.rating));

Descending order:

list.sort((a, b) ->
    Double.compare(b.rating, a.rating));

Reversing a and b reverses the sorting order.

Our program sorts ratings in descending order
so that the highest-rated movie appears first.

Alternative syntax:

list.sort(Comparator.comparingDouble(
    (Movie m) -> m.rating).reversed());

comparingDouble() creates a Comparator based
on a double property.

reversed() reverses its ordering.

================== 8. SORTING BY YEAR ===============

list.sort(Comparator.comparingInt(m -> m.year));

comparingInt() extracts an integer property
and creates a Comparator.

Equivalent code:

list.sort((a, b) ->
    Integer.compare(a.year, b.year));

Ascending year:
Oldest movies first.

Descending year:

list.sort((a, b) ->
    Integer.compare(b.year, a.year));

Sorting alphabetically by title:

list.sort(Comparator.comparing(m -> m.title));

Sorting changes the order of the original list,
not the actual Movie objects.

================== 9. COMPARABLE VS COMPARATOR ======

Comparable:
Defines natural ordering inside a class.

class Movie implements Comparable<Movie> {
    int year;

    public int compareTo(Movie m) {
        return Integer.compare(year, m.year);
    }
}

Comparator:
Defines external custom ordering.

list.sort(Comparator.comparingInt(m -> m.year));

Comparable uses compareTo().
Comparator uses compare().

Comparator is preferable here because the same
Movie objects have multiple sorting criteria.

================== 10. FILTERING BY GENRE ===========

String g = sc.next();

for(Movie m : list) {
    if(m.genre.equalsIgnoreCase(g))
        m.display();
}

The enhanced for loop visits each Movie object.

equalsIgnoreCase() compares Strings while
ignoring uppercase and lowercase differences.

Example:

"Action".equalsIgnoreCase("action") -> true

String comparison:

equals()           -> Case-sensitive comparison.
equalsIgnoreCase() -> Case-insensitive comparison.
contains()         -> Checks for substring.

Avoid using == for String content comparison.

== compares references.
equals() compares String contents.

Filtering can also be performed using Streams:

list.stream()
    .filter(m -> m.genre.equalsIgnoreCase(g))
    .forEach(m -> m.display());

Filtering does not remove movies from the list.

================== 11. HASHMAP ======================

HashMap stores data as key-value pairs.

Syntax:

HashMap<KeyType, ValueType> map = new HashMap<>();

Example:

HashMap<String, Integer> count = new HashMap<>();

count.put("Action", 2);
count.put("SciFi", 3);

Keys must be unique.
Values may be duplicated.

Adding an existing key replaces its old value.

count.put("Action", 5);

Action now has value 5 instead of 2.

HashMap uses hashing for efficient key lookup.
It does not guarantee iteration order.

================== 12. HASHMAP METHODS ==============

map.put(key, value);
Adds or replaces a key-value pair.

map.get(key);
Returns the associated value, or null if absent
(or if the associated value is null).

map.containsKey(key);
Checks whether a key exists.

map.containsValue(value);
Checks whether a matching value exists.

map.remove(key);
Removes a key-value pair.

map.keySet();
Returns all keys as a Set.

map.values();
Returns a Collection of all values.

map.entrySet();
Returns a Set of key-value entries.

map.size();
Returns number of key-value pairs.

================== 13. HIGHEST RATED MOVIE ==========

HashMap<String, Movie> best = new HashMap<>();

Key   = Genre
Value = Movie object with highest rating

For each movie:

for(Movie m : list) {

    if(!best.containsKey(m.genre) ||
       m.rating > best.get(m.genre).rating) {

        best.put(m.genre, m);
    }
}

Condition 1:

!best.containsKey(m.genre)

Checks whether the genre is absent from the map.

Condition 2:

m.rating > best.get(m.genre).rating

Compares the current movie's rating with the
rating of the previously stored best movie.

If either condition is true, store the current
movie as the best movie for that genre.

Why store the Movie instead of only rating?

HashMap<String, Double> stores only ratings.

HashMap<String, Movie> preserves title, genre,
rating and year together.

================== 14. SHORT-CIRCUIT EVALUATION =====

if(!best.containsKey(m.genre) ||
   m.rating > best.get(m.genre).rating)

Logical OR (||) uses short-circuit evaluation.

If the first condition is true, Java does not
evaluate the second condition.

This prevents NullPointerException when the
genre does not yet exist in the map.

For example:

best.get("Comedy") returns null if absent.

Accessing:

best.get("Comedy").rating

would cause NullPointerException.

The containsKey() check prevents this in
our program, which stores non-null Movie values.

================== 15. TRAVERSING HASHMAP ===========

Using values():

for(Movie m : best.values())
    m.display();

Returns Movie objects stored as values.

Using keySet():

for(String genre : best.keySet())
    System.out.println(genre);

Using entrySet():

for(Map.Entry<String, Movie> e : best.entrySet()) {

    System.out.println(e.getKey());
    e.getValue().display();
}

getKey()   -> Genre
getValue() -> Movie object

Use entrySet() when both key and value
are explicitly required.

================== 16. HASHMAP VS TREEMAP ============

HashMap:
- No guaranteed iteration order.
- Expected O(1) insertion and lookup.
- Uses hashing.

TreeMap:
- Stores keys in sorted order.
- O(log n) insertion and lookup.
- Uses a balanced search tree.

LinkedHashMap:
- Maintains insertion order by default.
- Expected O(1) insertion and lookup.

Alternative:

Map<String, Movie> best = new TreeMap<>();

This would display genres in alphabetical order.

================== 17. FORMATTED OUTPUT =============

void display() {
    System.out.printf("%-15s %-10s %.1f %d%n",
                      title, genre, rating, year);
}

Format specifiers:

%s     -> String
%d     -> Integer
%f     -> Floating-point number
%.1f   -> One decimal place
%.2f   -> Two decimal places
%n     -> Platform-specific new line
%15s   -> Right-aligned String, minimum width 15
%-15s  -> Left-aligned String, minimum width 15

Example output:

Inception       Action     8.8 2010
Interstellar    SciFi      8.7 2014
Dark Knight     Action     9.0 2008

Difference:

println()     -> Prints values with a new line.
printf()      -> Prints formatted output.
String.format -> Returns a formatted String.

================== 18. STREAM ALTERNATIVE ===========

The highest-rated movie in each genre can also
be found using Java Streams.

import java.util.stream.*;

Map<String, Optional<Movie>> best = list.stream()
    .collect(Collectors.groupingBy(
        m -> m.genre,
        Collectors.maxBy(
            Comparator.comparingDouble(m -> m.rating))));

groupingBy():
Groups movies according to genre.

maxBy():
Finds the maximum movie within each group.

Optional<Movie>:
Represents a Movie value that may or may not
be present.

Our main implementation uses HashMap and a
normal loop because it is easier to explain.

================== 19. DRY RUN ======================

Original movies:

Title          Genre    Rating   Year
Inception      Action   8.8      2010
Interstellar   SciFi    8.7      2014
Dark Knight    Action   9.0      2008
Avatar         SciFi    7.9      2009

SORT BY RATING:

Dark Knight    9.0
Inception      8.8
Interstellar   8.7
Avatar         7.9

SORT BY YEAR:

Dark Knight    2008
Avatar         2009
Inception      2010
Interstellar   2014

FILTER GENRE = Action:

Inception
Dark Knight

HIGHEST RATED PER GENRE:

Initially:
best = {}

Process Inception:
Action absent.
Insert Action -> Inception (8.8)

Process Interstellar:
SciFi absent.
Insert SciFi -> Interstellar (8.7)

Process Dark Knight:
Action exists.
9.0 > 8.8
Replace Inception with Dark Knight.

Process Avatar:
SciFi exists.
7.9 < 8.7
Keep Interstellar.

Final HashMap:

Action -> Dark Knight (9.0)
SciFi  -> Interstellar (8.7)

================== 20. ALGORITHM ====================

1. Define Movie class and constructor.
2. Define display() for formatted output.
3. Create ArrayList<Movie>.
4. Add sample Movie objects.
5. Display menu using do-while.
6. Sort by rating using Comparator.
7. Sort by year using Comparator.
8. Filter by genre using String comparison.
9. Create HashMap for highest-rated movies.
10. Traverse movies and update map if needed.
11. Display map values.
12. Repeat until Exit.

================== 21. TIME COMPLEXITY ==============

n = Number of movies
g = Number of unique genres

Adding a movie:         O(1) amortized
Sorting:                O(n log n) worst case
Filtering by genre:     O(n)
Finding best per genre: O(n) expected
Displaying best movies: O(g) for a compact map

Movie list storage:     O(n)
Additional map storage: O(g)

Finding best movies does not require sorting.
A single traversal is sufficient.

================== 22. VIVA QUESTIONS ===============

Q. Why use ArrayList?
It is dynamically resizable and supports sorting.

Q. What are Generics?
A mechanism providing compile-time type safety.

Q. What is HashMap?
A collection implementation storing key-value
pairs using hashing.

Q. Can HashMap have duplicate keys?
No. Inserting an existing key replaces its value.

Q. Can HashMap have duplicate values?
Yes.

Q. Why use genre as the key?
Each genre should have one highest-rated movie.

Q. Why store an entire Movie object as value?
To preserve its title, rating, genre and year.

Q. What is containsKey()?
Checks whether the specified key exists.

Q. Difference between get() and put()?
get() retrieves a value.
put() inserts or replaces a value.

Q. Difference between keySet() and values()?
keySet() returns all keys.
values() returns all values.

Q. What is entrySet()?
Returns all key-value entries.

Q. What is hashing?
Transforming a key into a hash value used to
help locate entries efficiently.

Q. What is a hash collision?
When different keys produce the same hash value.

Q. Does HashMap maintain sorted order?
No. TreeMap maintains sorted key order.

Q. What is Comparator?
An interface defining custom object ordering.

Q. Difference between Comparable and Comparator?
Comparable defines natural ordering.
Comparator defines external/custom ordering.

Q. How do you sort in descending order?
Reverse the comparison or use reversed().

Q. Why use Double.compare() for ratings?
It safely compares double values and returns
the integer result required by Comparator.

Q. What is a lambda expression?
A concise implementation of a functional interface.

Q. What is equalsIgnoreCase()?
Compares String contents without case sensitivity.

Q. What is short-circuit evaluation?
Skipping further condition evaluation when the
logical result is already determined.

Q. Why use || instead of && in best movie logic?
Insert if the genre is absent OR if the current
movie has a higher rating.

Q. What happens when two movies have equal ratings?
The first encountered movie is retained because
we use > rather than >=.

Q. Is sorting required to find the maximum?
No. Linear traversal is enough.

Q. What is printf()?
A method used to print formatted output.

Q. What does %-15s mean?
Left-align a String in a minimum width of 15.

Q. Difference between Assignment 7 and 8?

Assignment 7:
CRUD operations, searching and sorting using List.

Assignment 8:
Sorting, filtering, grouping and finding the
best object per category using List and Map.

================== 23. COMMON MISTAKES ==============

1. Comparing Strings using ==.
2. Using list.length instead of list.size().
3. Using HashMap<String, double> instead of
   wrapper types or object types.
4. Accessing best.get(genre).rating without
   checking whether the genre exists.
5. Using && instead of || in maximum logic.
6. Reversing the intended sorting order.
7. Assuming HashMap maintains insertion order.
8. Using %d to display a double rating.
9. Forgetting the terminal operation in Streams.
10. Forgetting break in switch statements.

================== 24. LIMITATIONS ==================

- Movie dataset is predefined.
- No permanent file or database storage.
- Only one best movie is retained per genre.
- Genre input accepts a single token.
- No validation of numeric input.
- Sorting by rating is descending.
- Sorting by year is ascending.
- Map output order is not guaranteed.

================== 25. EXECUTION ====================

Filename:
ass8.java

Compile:
javac ass8.java

Run:
java ass8

Requires Java 8 or later.
No external dependencies required.

====================================================
                 END OF ASSIGNMENT 8
====================================================
*/
