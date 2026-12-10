import java.util.*;

public class ass7 {
    static class Product {
        int id, qty;
        String name;
        double price;
        Product(int i, String n, int q, double p) { id=i; name=n; qty=q; price=p; }
        public String toString() { return id+" "+name+" Qty="+qty+" Price="+price; }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer, Product> items = new LinkedHashMap<>();
        while (true) {
            System.out.print("\n1.Add 2.Update 3.Delete 4.Sort price 5.Sort qty 6.Search 7.Display 8.Exit: ");
            int ch = sc.nextInt();
            if (ch == 8) break;
            if (ch == 1 || ch == 2) {
                System.out.print("ID: "); int id = sc.nextInt();
                if (ch == 1 && items.containsKey(id)) { System.out.println("Duplicate ID"); continue; }
                if (ch == 2 && !items.containsKey(id)) { System.out.println("Not found"); continue; }
                System.out.print("Name (one word), quantity, price: ");
                String name = sc.next(); int qty = sc.nextInt(); double price = sc.nextDouble();
                if (qty < 0 || price < 0) { System.out.println("Invalid values"); continue; }
                items.put(id, new Product(id, name, qty, price));
            } else if (ch == 3) {
                System.out.print("ID: ");
                if (items.remove(sc.nextInt()) == null) System.out.println("Not found");
            } else if (ch == 4 || ch == 5) {
                List<Product> list = new ArrayList<>(items.values());
                if (ch == 4) list.sort(Comparator.comparingDouble(p -> p.price));
                else list.sort(Comparator.comparingInt(p -> p.qty));
                for (Product p : list) System.out.println(p);
            } else if (ch == 6) {
                System.out.print("Name: "); String name = sc.next();
                boolean found = false;
                for (Product p : items.values())
                    if (p.name.equalsIgnoreCase(name)) { System.out.println(p); found = true; }
                if (!found) System.out.println("Not found");
            } else if (ch == 7) {
                for (Product p : items.values()) System.out.println(p);
            } else System.out.println("Invalid choice");
        }
    }
}

/*
ASSIGNMENT 7 - INVENTORY USING COLLECTIONS AND GENERICS
Run: javac ass7.java && java ass7
1. Product is a class storing ID, name, quantity and price.
2. Map<Integer, Product> uses generics: keys must be Integer and values Product.
3. LinkedHashMap preserves insertion order. put adds/replaces; remove deletes.
4. containsKey prevents duplicate IDs and updates to nonexistent items.
5. ArrayList copies the values for sorting. Comparator selects price or quantity.
6. equalsIgnoreCase searches by exact name without case sensitivity.
7. toString() defines how a Product is printed; the loop implements the menu.
Try: Add ID 1 Pen 20 10; Add ID 2 Book 5 100; sort, search, update, delete.
*/
