import java.io.*;
import java.util.Scanner;

public class ass5 {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String msg) { super(msg); }
    }
    static void add(String name, int age, String disease)
            throws InvalidAgeException, IOException {
        if (age < 0 || age > 120) throw new InvalidAgeException("Age must be 0-120");
        if (name.trim().isEmpty() || disease.trim().isEmpty())
            throw new IllegalArgumentException("Name and disease required");
        try (BufferedWriter w = new BufferedWriter(new FileWriter("patients.txt", true))) {
            w.write(name + " | " + age + " | " + disease);
            w.newLine();
        }
    }
    static void display() throws IOException {
        try (BufferedReader r = new BufferedReader(new FileReader("patients.txt"))) {
            String line;
            while ((line = r.readLine()) != null) System.out.println(line);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\n1.Add 2.Display 3.Exit: ");
            String ch = sc.nextLine();
            try {
                if (ch.equals("1")) {
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Age: "); int age = Integer.parseInt(sc.nextLine());
                    System.out.print("Disease: "); String disease = sc.nextLine();
                    add(name, age, disease);
                    System.out.println("Record saved");
                } else if (ch.equals("2")) display();
                else if (ch.equals("3")) break;
                else System.out.println("Invalid choice");
            } catch (InvalidAgeException | IOException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

/*
ASSIGNMENT 5 - HOSPITAL PATIENT RECORD MANAGER
Run: javac ass5.java && java ass5
1. InvalidAgeException extends Exception: a custom checked exception.
2. throw raises an exception; throws declares that a method can pass it to caller.
3. add() validates age, name and disease. Invalid input is caught in main.
4. FileWriter(..., true) opens patients.txt in append mode (old records stay).
5. BufferedWriter writes lines; BufferedReader reads until readLine returns null.
6. try-with-resources automatically closes the file even when an exception occurs.
7. IOException catches file errors; IllegalArgumentException also catches invalid numbers.
8. patients.txt is created in the working directory; a missing file on Display is handled.
Try adding a fictional patient, then displaying, then entering an age of -1.
*/
