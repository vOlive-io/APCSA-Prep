import java.util.Scanner;
import java.util.Timer;
import java.util.concurrent.*;
import java.time.*;
import java.time.Instant;
import java.time.Duration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        while(true) {
            Scanner scan = new Scanner(System.in);
            System.out.println("APCSA Prep!");
            System.out.println("1 - MCQ Practice");
            System.out.println("2 - Statistics");
            int input = scan.nextInt();
            switch (input) {
                case 1: MCQ();
                default: System.out.print("Invalid Choice.");
            }
        }
    }
   public static void MCQ() {
        String[] questions = {
                "A car dealership needs a program to store information about the cars for sale. For\n" +
                        "each car, they want to keep track of the following information: number of doors\n" +
                        "(2 or 4), whether the car has air conditioning, and its average number of miles\n" +
                        "per gallon. Which of the following is the best object-oriented program design?",
                "Consider the following declarations.\n" +
                        "public interface Shape\n" +
                        "{\n" +
                        "int isLargerThan(Shape other);\n" +
                        "// Other methods not shown\n" +
                        "}\n" +
                        "public class Circle implements Shape\n" +
                        "{\n" +
                        "// Other methods not shown\n" +
                        "}\n" +
                        "Which of the following method headings of isLargerThan can be added to the\n" +
                        "declaration of the Circle class so that it will satisfy the Shape interface?\n" +
                        "I. public int isLargerThan(Shape other)\n" +
                        "II. public int isLargerThan(Circle other)\n" +
                        "III. public boolean isLargerThan(Object other)",
                "",
                "",
        };
        String[][] answers = {
                {"Use one class, Car, with three instance variables:\n" +
                        "int numDoors, boolean hasAir, and\n" +
                        "double milesPerGallon.", "Use four unrelated classes: Car, Doors, AirConditioning, and\n" +
                        "MilesPerGallon", "Use a class Car with three subclasses: Doors, AirConditioning, and\n" +
                        "MilesPerGallon.", "Use a class Car, with a subclass Doors, with a subclass\n" +
                        "AirConditioning, with a subclass MilesPerGallon", "A"},
                {"I Only", "II Only", "III Only", "I and II Only", "A"},
                {"", "", "", "", ""},
                {"", "", "", "", ""}
        };
        int practice = 10;
        while(practice > 0) {
            int key = (int) (Math.random() * questions.length);
            System.out.println(questions[key] + "\n");
            System.out.println("(A) " + answers[key][0]);
            System.out.println("(B) " + answers[key][1]);
            System.out.println("(C) " + answers[key][2]);
            System.out.println("(D) " + answers[key][3]);
            System.out.print("\n Your answer: ");
            Scanner scan = new Scanner(System.in);
            String answer = scan.nextLine();
            if(answers[key][4].equals(answer.toUpperCase())) {System.out.println("Correct!");}
            else { System.out.println("Wrong! The answer was " + answers[key][4] + "!");}
            for (int i = 0; i < 50; i++) {
                try {
                    Thread.sleep(100);
                    System.out.print(".");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            System.out.print("\n\n\n\n");
            practice--;
        }
        //double before = System.currentTimeMillis();
   }
}