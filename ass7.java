
import java.util.*;

public class ass7 {

    static class Product {
        int id, qty;
        String name;
        double price;

        Product(int id, String name, int qty, double price) {
            this.id = id;
            this.name = name;
            this.qty = qty;
            this.price = price;
        }

        public String toString() {
            return id + " " + name + " " + qty + " " + price;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Product> list = new ArrayList<>();
        int ch;

        do {
            System.out.println("\n1.Add 2.Update 3.Delete 4.Sort Price");
            System.out.println("5.Sort Quantity 6.Search 7.Display 8.Exit");

            ch = sc.nextInt();

            switch(ch) {

                case 1:
                    System.out.println("Enter ID, Name, Quantity, Price:");

                    list.add(new Product(
                        sc.nextInt(), sc.next(),
                        sc.nextInt(), sc.nextDouble()));
                    break;

                case 2:
                    System.out.println("Enter ID and new quantity:");
                    int id = sc.nextInt();
                    int qty = sc.nextInt();

                    for(Product p : list) {
                        if(p.id == id) {
                            p.qty = qty;
                            break;
                        }
                    }
                    break;

                case 3:
                    System.out.println("Enter ID:");
                    int del = sc.nextInt();

                    list.removeIf(p -> p.id == del);
                    break;

                case 4:
                    list.sort(Comparator.comparingDouble(p -> p.price));
                    System.out.println(list);
                    break;

                case 5:
                    list.sort(Comparator.comparingInt(p -> p.qty));
                    System.out.println(list);
                    break;

                case 6:
                    System.out.println("Enter product name:");
                    String name = sc.next();

                    for(Product p : list) {
                        if(p.name.equalsIgnoreCase(name))
                            System.out.println(p);
                    }
                    break;

                case 7:
                    for(Product p : list)
                        System.out.println(p);
                    break;

                case 8:
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(ch != 8);

        sc.close();
    }
}





































































































































































































































































































/*
====================================================
     ASSIGNMENT 7 - SMART INVENTORY MANAGEMENT
====================================================

AIM:
Develop an Inventory Management System using
Java Collections and Generics to add, update,
delete, search and sort products.

================== 1. COLLECTIONS FRAMEWORK ========

Java Collections Framework provides interfaces
and classes for storing and manipulating objects.

Hierarchy:

            Iterable
                |
            Collection
           /    |     \
         List  Set    Queue
          |     |       |
     ArrayList HashSet PriorityQueue
     LinkedList TreeSet

Map is a separate interface in the framework.

            Map
          /  |   \
    HashMap TreeMap LinkedHashMap

Collection:
An interface representing a group of objects.

Collections:
A utility class providing sorting, searching,
reversing and other operations.

================== 2. TYPES OF COLLECTIONS =========

List:
- Maintains element order.
- Allows duplicates.
- Supports index-based access.
- Examples: ArrayList, LinkedList.

Set:
- Does not allow duplicate elements.
- HashSet has no guaranteed iteration order.
- TreeSet maintains sorted order.

Queue:
- Used for processing elements.
- Commonly follows FIFO ordering.
- PriorityQueue processes elements by priority.

Map:
- Stores key-value pairs.
- Keys must be unique.
- Values may be duplicated.

This assignment uses ArrayList because products
can be added, removed and sorted easily.

================== 3. ARRAY VS ARRAYLIST ============

Array:

Product[] arr = new Product[10];

- Fixed size.
- Can store primitives and objects.
- Uses arr.length.
- Access using arr[i].

ArrayList:

ArrayList<Product> list = new ArrayList<>();

- Dynamically resizable.
- Stores objects.
- Uses list.size().
- Access using list.get(i).

ArrayList internally uses a resizable array.

When capacity is insufficient, a larger internal
array may be allocated and elements are copied.

Size:
Number of elements currently stored.

Capacity:
Number of elements the internal array can hold
before requiring expansion.

================== 4. GENERICS ======================

Generics provide compile-time type safety.

Syntax:

ArrayList<Product> list = new ArrayList<>();

<Product> specifies the allowed element type.

Valid:

list.add(new Product(1, "Pen", 10, 20));

Invalid:

list.add("Hello");

A String cannot be inserted into a Product list.

Without generics:

ArrayList list = new ArrayList();

Different object types can be inserted, which
may lead to runtime type-casting errors.

Advantages of generics:
1. Compile-time type checking.
2. Reduces explicit type casting.
3. Improves code readability.
4. Supports reusable classes and methods.

Diamond operator:

new ArrayList<>();

Java infers the generic type from the declaration.

================== 5. WRAPPER CLASSES ===============

Generics cannot directly use primitive types.

Primitive     Wrapper
int           Integer
double        Double
float         Float
char          Character
boolean       Boolean
long          Long

Incorrect:

ArrayList<int> list = new ArrayList<>();

Correct:

ArrayList<Integer> list = new ArrayList<>();

Autoboxing:

Integer x = 10;

Automatically converts int to Integer.

Unboxing:

int y = x;

Automatically converts Integer to int.

================== 6. GENERIC CLASS AND METHOD ======

Generic class syntax:

class Box<T> {
    T value;

    void set(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}

Usage:

Box<Integer> b = new Box<>();
b.set(10);

Box<String> s = new Box<>();
s.set("Hello");

Generic method:

static <T> void display(T value) {
    System.out.println(value);
}

T represents a type parameter.

Our assignment uses an existing generic class,
ArrayList<Product>, rather than creating a
custom generic class.

================== 7. PRODUCT CLASS =================

static class Product {
    int id, qty;
    String name;
    double price;

    Product(int id, String name, int qty, double price) {
        this.id = id;
        this.name = name;
        this.qty = qty;
        this.price = price;
    }
}

Each Product object stores:
- Unique product ID (intended identifier)
- Product name
- Available quantity
- Product price

Constructor initializes object properties.

this.id refers to the instance variable.
id refers to the constructor parameter.

The static nested class avoids naming conflicts
with other assignments.

================== 8. ARRAYLIST METHODS =============

ArrayList<Product> list = new ArrayList<>();

list.add(p);
Adds a product at the end.

list.add(0, p);
Inserts a product at index 0.

list.get(0);
Returns the product at index 0.

list.set(0, p);
Replaces the product at index 0.

list.remove(0);
Removes the product at index 0.

list.remove(p);
Removes the first matching product object.

list.size();
Returns number of products.

list.isEmpty();
Checks whether the list is empty.

list.clear();
Removes all products.

list.contains(p);
Checks whether a matching object exists.

list.indexOf(p);
Returns index of matching object, or -1.

================== 9. CRUD OPERATIONS ===============

CRUD stands for:

C -> Create
R -> Read
U -> Update
D -> Delete

CREATE:

list.add(new Product(101, "Laptop", 5, 50000));

READ:

for(Product p : list)
    System.out.println(p);

UPDATE:

for(Product p : list) {
    if(p.id == 101) {
        p.qty = 15;
        break;
    }
}

DELETE:

list.removeIf(p -> p.id == 101);

CRUD operations are fundamental to inventory
systems, databases and backend applications.

================== 10. ADDING PRODUCTS ==============

list.add(new Product(
    sc.nextInt(),
    sc.next(),
    sc.nextInt(),
    sc.nextDouble()));

Input:

101 Laptop 5 50000

Equivalent expanded code:

int id = sc.nextInt();
String name = sc.next();
int qty = sc.nextInt();
double price = sc.nextDouble();

Product p = new Product(id, name, qty, price);

list.add(p);

The ArrayList grows automatically.

Production systems should validate duplicate IDs,
negative quantities and negative prices.

================== 11. UPDATING PRODUCTS ============

for(Product p : list) {
    if(p.id == id) {
        p.qty = qty;
        break;
    }
}

Working:

1. Traverse every product.
2. Compare its ID with the entered ID.
3. If matching, update quantity.
4. Stop searching using break.

p refers to the existing Product object.

Therefore:

p.qty = qty;

modifies the object already referenced by the list.

To update price:

p.price = newPrice;

To update name:

p.name = newName;

This implementation updates quantity only
for simplicity.

================== 12. DELETING PRODUCTS ============

list.removeIf(p -> p.id == del);

removeIf() removes all elements satisfying
the specified condition.

p -> p.id == del

This lambda returns true if the product ID
matches the entered ID.

Example:

Products: 101, 102, 103

list.removeIf(p -> p.id == 102);

Remaining products: 101, 103

removeIf() accepts a Predicate.

Predicate:
A functional interface that returns boolean.

================== 13. ITERATOR =====================

An Iterator is used to traverse a collection.

Syntax:

Iterator<Product> it = list.iterator();

while(it.hasNext()) {
    Product p = it.next();
    System.out.println(p);
}

hasNext():
Checks whether another element exists.

next():
Returns the next element.

remove():
Removes the last element returned by next().

Safe deletion using Iterator:

Iterator<Product> it = list.iterator();

while(it.hasNext()) {
    Product p = it.next();

    if(p.id == del) {
        it.remove();
        break;
    }
}

Avoid modifying a normal ArrayList directly
while traversing it using an enhanced for loop.

Incorrect pattern:

for(Product p : list) {
    if(p.id == del)
        list.remove(p);
}

This may cause ConcurrentModificationException.

Use Iterator.remove() or removeIf() instead.

Updating a product's individual fields does
not structurally modify the ArrayList.

================== 14. SEARCHING PRODUCTS ===========

for(Product p : list) {
    if(p.name.equalsIgnoreCase(name))
        System.out.println(p);
}

This performs linear search.

Linear search checks elements one by one.

Time complexity: O(n)

String comparison methods:

equals():
Case-sensitive content comparison.

equalsIgnoreCase():
Case-insensitive content comparison.

contains():
Checks whether a substring exists.

Example:

"Laptop".equals("laptop")           -> false
"Laptop".equalsIgnoreCase("laptop") -> true
"Laptop".contains("Lap")            -> true

For partial case-insensitive searching:

if(p.name.toLowerCase().contains(
        name.toLowerCase())) {
    System.out.println(p);
}

IMPORTANT:

== compares object references for Strings.

equals() compares actual String contents.

================== 15. COMPARATOR ===================

Comparator is an interface used to define
custom ordering between objects.

Syntax:

Comparator<Product> c =
    (a, b) -> Double.compare(a.price, b.price);

Comparator returns:

Negative -> a comes before b.
Zero     -> Equal in ordering.
Positive -> a comes after b.

Sort ascending by price:

list.sort((a, b) ->
    Double.compare(a.price, b.price));

Simplified syntax:

list.sort(Comparator.comparingDouble(p -> p.price));

comparingDouble() extracts a double property
and creates a suitable Comparator.

Sort by quantity:

list.sort(Comparator.comparingInt(p -> p.qty));

Sort by name:

list.sort(Comparator.comparing(p -> p.name));

================== 16. ASCENDING AND DESCENDING =====

Ascending:

list.sort(Comparator.comparingDouble(p -> p.price));

Lowest price appears first.

Descending:

list.sort(Comparator.comparingDouble(
    (Product p) -> p.price).reversed());

Highest price appears first.

reversed() reverses the Comparator's ordering.

Alternative descending comparison:

list.sort((a, b) ->
    Double.compare(b.price, a.price));

Sorting modifies the order of the original list.

================== 17. COMPARABLE VS COMPARATOR =====

Comparable:
Defines natural ordering inside a class.

Example:

class Product implements Comparable<Product> {
    int id;

    public int compareTo(Product p) {
        return Integer.compare(id, p.id);
    }
}

Sorting:

Collections.sort(list);

Comparator:
Defines external custom ordering.

Example:

list.sort(Comparator.comparingInt(p -> p.qty));

Difference:

Comparable:
- Uses compareTo().
- Defines natural ordering.
- Implemented by the class itself.

Comparator:
- Uses compare().
- Allows different sorting criteria.
- Can be defined outside the class.

Comparator is preferable in this assignment
because products can be sorted by multiple fields.

================== 18. TOSTRING METHOD ===============

Every Java class inherits methods from Object.

toString() returns a String representation
of an object.

Default output may resemble:

ass7$Product@1a2b3c

To display meaningful product information:

public String toString() {
    return id + " " + name + " " + qty + " " + price;
}

Recommended annotation:

@Override
public String toString() {
    return id + " " + name;
}

When we write:

System.out.println(p);

Java uses the object's toString() representation.

When we write:

System.out.println(list);

The list displays its elements using their
String representations.

Example:

[101 Laptop 5 50000.0, 102 Mouse 20 500.0]

================== 19. FORMATTED OUTPUT =============

Alternative to simple String concatenation:

public String toString() {
    return String.format(
        "%d %-12s %d %.2f", id, name, qty, price);
}

Format specifiers:

%d    -> Integer
%s    -> String
%.2f  -> Two decimal places
%-12s -> Left-aligned String, minimum width 12
%n    -> New line

String.format() returns a formatted String.

System.out.printf() prints formatted output.

================== 20. LAMBDA EXPRESSIONS ===========

A lambda expression provides a concise
implementation of a functional interface.

Syntax:

parameter -> expression

Examples:

p -> p.price
p -> p.qty
p -> p.id == del

Multiple parameters:

(a, b) -> Integer.compare(a.qty, b.qty)

Used in:

removeIf()        -> Predicate
comparingInt()    -> ToIntFunction
comparingDouble() -> ToDoubleFunction

Introduced in Java 8.

================== 21. HASHMAP ALTERNATIVE ==========

Instead of an ArrayList, products could be
stored using a Map with IDs as keys.

HashMap<Integer, Product> map = new HashMap<>();

Add:

map.put(101, new Product(101, "Laptop", 5, 50000));

Search by ID:

Product p = map.get(101);

Update:

map.get(101).qty = 15;

Delete:

map.remove(101);

Display:

for(Product p : map.values())
    System.out.println(p);

HashMap provides expected O(1) lookup by key.

ArrayList requires O(n) search by product ID.

However, ArrayList is simpler for sorting and
displaying all products in this assignment.

================== 22. DRY RUN ======================

Add three products:

ID    Name       Qty    Price
101   Laptop      5     50000
102   Mouse      20       500
103   Keyboard   10      1500

Update:

ID = 101
New quantity = 8

Result:

101 Laptop 8 50000

Sort by price:

102 Mouse    20 500
103 Keyboard 10 1500
101 Laptop    8 50000

Sort by quantity:

101 Laptop    8 50000
103 Keyboard 10 1500
102 Mouse    20 500

Search:

Name = mouse

Output:

102 Mouse 20 500

Delete:

ID = 102

Remaining inventory:

101 Laptop 8 50000
103 Keyboard 10 1500

================== 23. ALGORITHM ====================

1. Create Product class and constructor.
2. Override toString() for displaying products.
3. Create ArrayList<Product>.
4. Display menu using do-while.
5. Accept choice using Scanner.
6. Use add() to create products.
7. Traverse list to update quantity.
8. Use removeIf() to delete products.
9. Use Comparator to sort products.
10. Use equalsIgnoreCase() to search by name.
11. Display inventory using enhanced for loop.
12. Repeat until Exit.

================== 24. TIME COMPLEXITY ==============

Let n = number of products.

ArrayList operations:

Access by index:        O(1)
Add at end:             O(1) amortized
Insert at beginning:    O(n)
Search by ID or name:   O(n)
Update by ID:           O(n)
Delete using removeIf:  O(n)
Display all products:   O(n)
Sorting:                O(n log n) worst case

Overall product storage: O(n)

Amortized O(1):
Most additions are constant time, but occasional
resizing requires copying existing elements.

================== 25. VIVA QUESTIONS ===============

Q. What is Java Collections Framework?
A framework of interfaces and classes for
storing and manipulating groups of objects.

Q. Why use ArrayList instead of an array?
ArrayList can grow and shrink dynamically.

Q. What are Generics?
A mechanism providing type-safe reusable code.

Q. Can ArrayList store primitive data types?
Not directly. Wrapper classes are used.

Q. Difference between List and Set?
List allows duplicates.
Set prevents duplicates.

Q. Difference between HashMap and ArrayList?
HashMap stores key-value pairs.
ArrayList stores indexed elements.

Q. Difference between ArrayList and LinkedList?
ArrayList uses a dynamic array.
LinkedList uses linked nodes.

Q. Which is faster for random index access?
ArrayList, with O(1) access.

Q. What is CRUD?
Create, Read, Update and Delete.

Q. What is an Iterator?
An object used to traverse a collection.

Q. What is ConcurrentModificationException?
An exception that may occur when a collection
is structurally modified during iteration
in an unsupported manner.

Q. What is removeIf()?
Removes elements satisfying a Predicate.

Q. What is a Predicate?
A functional interface returning boolean.

Q. What is Comparator?
An interface defining custom sorting order.

Q. Difference between Comparable and Comparator?
Comparable uses compareTo() for natural ordering.
Comparator uses compare() for custom ordering.

Q. What is toString()?
A method returning an object's String representation.

Q. Why override toString()?
To display meaningful object information.

Q. Does sorting create new Product objects?
No. It rearranges references within the list.

Q. Does p.qty = 10 update the list's product?
Yes, because p refers to the existing object.

Q. Difference between equals() and ==?
For objects, == compares references.
equals() checks equality as defined by the class.

Q. Difference between equals and equalsIgnoreCase?
The latter ignores case differences in Strings.

Q. Difference between Collection and Collections?
Collection is an interface.
Collections is a utility class.

Q. Is ArrayList synchronized?
No. It is not thread-safe by default.

Q. How can ArrayList be synchronized?

List<Product> list =
    Collections.synchronizedList(new ArrayList<>());

External synchronization is still required
during iteration.

Q. What is the difference between size and capacity?
Size is the number of stored elements.
Capacity is the internal storage available
before expansion is required.

================== 26. COMMON MISTAKES ==============

1. Using list.length instead of list.size().
2. Using list[i] instead of list.get(i).
3. Using primitive types directly in generics.
4. Comparing Strings using ==.
5. Removing elements directly during for-each.
6. Forgetting to override toString().
7. Confusing Comparator and Comparable.
8. Using the wrong comparator for descending sort.
9. Forgetting to initialize the ArrayList.
10. Assuming ArrayList automatically rejects
    duplicate product IDs.

================== 27. LIMITATIONS ==================

- Products are stored temporarily in memory.
- Duplicate IDs are not prevented.
- Negative quantity and price are not validated.
- Product names contain only one word.
- Update operation changes quantity only.
- Search performs exact case-insensitive matching.
- Sorting is ascending by default.
- Invalid numeric input is not handled.
- No message when a searched ID is not found.

================== 28. EXECUTION ====================

Filename:
ass7.java

Compile:
javac ass7.java

Run:
java ass7

Requires Java 8 or later.
No external dependencies required.

====================================================
                 END OF ASSIGNMENT 7
====================================================
*/
