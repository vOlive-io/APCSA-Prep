import java.util.Scanner;
import java.util.concurrent.*;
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
                "",
                "",
        };
        String[][] answers = new String[questions.length][4];
        //double before = System.currentTimeMillis();
   }
}