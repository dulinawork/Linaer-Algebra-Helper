
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            printMainMenu();
            choice = readChoice();

            switch (choice) {
                case 1:  week1();  break;
                case 2:  week2();  break;
                case 3:  week3();  break;
                case 4:  week4();  break;
                case 5:  week5();  break;
                case 6:  week6();  break;
                case 7:  week7();  break;
                case 8:  week8();  break;
                case 9:  week9();  break;
                case 10: week10(); break;
                case 11: week11(); break;
                case 12: week12(); break;
                case 13: week13(); break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Enter a number from 1 to 13 (or 0 to exit).");
            }
        } while (choice != 0);

        sc.close();
    }

    // ---------- Menu helpers ----------

    private static void printMainMenu() {
        System.out.println("\n=========================================");
        System.out.println("        LINEAR ALGEBRA HELPER");
        System.out.println("=========================================");
        for (int i = 1; i <= 13; i++) {
            System.out.printf("%2d.  Week %d%n", i, i);
        }
        System.out.println(" 0.  Exit");
        System.out.println("=========================================");
        System.out.print("Enter your choice: ");
    }

    private static int readChoice() {
        try {
            return sc.nextInt();
        } catch (InputMismatchException e) {
            sc.nextLine(); // clear the bad input
            return -1;     // falls into the default case
        }
    }

    // ---------- Week modules (fill these in) ----------

    private static void week1() { 
        Week1.run(sc);   // didnt even need to pass scanner !!! , no needd to pass now 
    
    }
    private static void week2()  { System.out.println("[Week 2 - TODO]"); }
    private static void week3()  { System.out.println("[Week 3 - TODO]"); }
    
    private static void week4()  {
        Week4.run();
        
    }
    private static void week5()  { System.out.println("[Week 5 - TODO]"); }
    private static void week6()  { System.out.println("[Week 6 - TODO]"); }
    private static void week7()  { System.out.println("[Week 7 - TODO]"); }
    private static void week8()  { System.out.println("[Week 8 - TODO]"); }
    private static void week9()  { System.out.println("[Week 9 - TODO]"); }
    private static void week10() { System.out.println("[Week 10 - TODO]"); }
    private static void week11() { System.out.println("[Week 11 - TODO]"); }
    private static void week12() { System.out.println("[Week 12 - TODO]"); }
    private static void week13() { System.out.println("[Week 13 - TODO]"); }
}