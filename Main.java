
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
        
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Enter a number from 1 to 10 (or 0 to exit).");
            }
        } while (choice != 0);

        sc.close();
    }

    // ---------- Menu helpers ----------

    private static void printMainMenu() {
        System.out.println("\n=========================================");
        System.out.println("        LINEAR ALGEBRA HELPER");
        System.out.println("=========================================");
        for (int i = 1; i <= 10; i++) {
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
    private static void week2()  { 
        Week2.run();
     }
    private static void week3()  { 
        Week3.run();
     }
    
    private static void week4()  {
        Week4.run();
        
    }
    private static void week5()  {
        Week5.run();
     }

    private static void week6()  { 
        Week6.run();
     }
    private static void week7()  { 
        
        Week7.run();
    }
    
    private static void week8()  { 
        Week8.run();
    }
    private static void week9()  { System.out.println("[Week 9 - TODO]"); }
    private static void week10() { System.out.println("[Week 10 - TODO]"); }
    
}