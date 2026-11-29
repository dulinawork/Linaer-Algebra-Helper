import java.util.InputMismatchException;
import java.util.Scanner;

public class Week7 {
    private static final String BOLD = "\u001B[1m";   // use to make the following text bold
    private static final String RESET = "\u001B[0m"; // use to reset the text style to normal in terminal

    private static Scanner sc = new Scanner(System.in);
    private static Determinant determinant;

    public static void run() {
        int choice;

        do {
            printMenu();
            choice = readInt();
            System.out.println();

            switch (choice) {
                case 1: 
                    int sqare;
                    System.out.print("Enter the size of the square matrix: ");
                    sqare = readInt();
                    determinant = new Determinant(sqare);
                    determinant.printDeterminat();
                    break;

                case 2:
                    System.out.println("Rules for calculating determinants:");
                    printDeterminantNote();
                    break;

                case 3:
                    if (determinant == null) {
                        System.out.println("Please create a determinant first (option 1).");
                    } else {
                        int value = determinant.calculateDeterminantValue();
                        System.out.println(BOLD + "The determinant value is: " + value + RESET);
                    }
                    break;

                case 4:
                    print2by2MatrixFormat();
                    calculateInverseOf2x2Matrix();
                    break;

                case 5:
                    printCarmerRuleFormat();
                    CarmetsRule();
                    break;

                case 6:
                    crossProductusingDerminates();
                    break;

                case 7:
                    TripleProductusingDerminates();
                    break;

                case 0:
                    System.out.println("Returning to the main menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Enter a number from 0 to 7.");
            }

        } while (choice != 0);
    }

    // ---------------------------------------------------------------
    // Menu
    // ---------------------------------------------------------------
    private static void printMenu() {
        System.out.println("\n==============================================");
        System.out.println("   WEEK 4 - Determinants\r\n" + "");
        System.out.println("================================================");
        System.out.println("  1.  get Determinants");
        System.out.println("  2.  Rules for Calculating Determinants");
        System.out.println("  3.  Calculate Determinants");
        System.out.println("  4.  Calculate Inverse of 2x2 Matrix");
        System.out.println("  5.  Carmer's Rule");
        System.out.println("  6.  Cross Product using Determinants");
        System.out.println("  7.  Scaler Triple Product using Determinants");
        System.out.println("  0.  Retuirn to Main Menu");
        System.out.println("================================================");
        System.out.print("Enter your choice: ");
    }

    // Safe integer input
    private static int readInt() {
        while (true) {
            try {
                int value = sc.nextInt();
                sc.nextLine(); // consume newline
                return value;
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Enter a number: ");
                sc.nextLine(); // clear invalid input
            }
        }
    }

    public static void printDeterminantNote() {
        System.out.println("========================================");
        System.out.println("       RULES FOR CALCULATING DETERMINANTS");
        System.out.println("========================================");
        System.out.println();

        System.out.println("For a 2 x 2 matrix:");
        System.out.println("        | a  b |");
        System.out.println("det(A) = | c  d | = ad - bc");
        System.out.println();

        System.out.println("DETERMINANT RULES");
        System.out.println("-----------------");
        System.out.println("1. Transposing a matrix does not change its determinant:");
        System.out.println("   det(A^T) = det(A)");
        System.out.println();

        System.out.println("2. Swapping two rows or two columns changes the sign");
        System.out.println("   of the determinant.");
        System.out.println();

        System.out.println("3. Multiplying one row or column by k multiplies the");
        System.out.println("   determinant by k.");
        System.out.println();

        System.out.println("4. Adding a multiple of one row to another row does not");
        System.out.println("   change the determinant. The same rule applies to columns.");
        System.out.println();

        System.out.println("5. If two rows or columns are equal or proportional,");
        System.out.println("   the determinant is 0.");
        System.out.println();

        System.out.println("6. If a row or column consists entirely of zeros,");
        System.out.println("   the determinant is 0.");
        System.out.println();

        System.out.println("7. For a triangular matrix, the determinant is the");
        System.out.println("   product of the entries on the main diagonal.");
        System.out.println();

        System.out.println("8. For square matrices A and B of the same size:");
        System.out.println("   det(AB) = det(A) * det(B)");
        System.out.println();

        System.out.println("9. The determinant of the identity matrix is 1.");
        System.out.println();

        System.out.println("10. A square matrix is invertible exactly when its");
        System.out.println("    determinant is nonzero.");
        System.out.println("========================================");
    }

    private static double calculateInverseOf2x2Matrix() {

        System.out.println("Enter the elements of the 2x2 matrix:");
        System.out.print("Enter a: ");  
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.print("Enter c: ");
        double c = sc.nextDouble();
        System.out.print("Enter d: ");
        double d = sc.nextDouble();
        double determinant = a * d - b * c;

        if (determinant == 0) {
            throw new ArithmeticException("The matrix is not invertible (determinant is zero).");
        }

        double[][] inverse = new double[2][2];
        inverse[0][0] = d / determinant;
        inverse[0][1] = -b / determinant;
        inverse[1][0] = -c / determinant;
        inverse[1][1] = a / determinant;

        System.out.println("Inverse of the 2x2 matrix:");
        System.out.printf("| %.2f  %.2f |\n", inverse[0][0], inverse[0][1]);
        System.out.printf("| %.2f  %.2f |\n", inverse[1][0], inverse[1][1]);

        return determinant;

    }
    
    public static double CarmetsRule(){
        System.out.println("Enter the coefficients of the equations:");
        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.print("Enter c: ");
        double c = sc.nextDouble();
        System.out.print("Enter d: ");
        double d = sc.nextDouble();
        System.out.print("Enter e: "); // e is the constant term for the first equation
        double e = sc.nextDouble();
        System.out.print("Enter f: "); // f is the constant term for the second equation
        double f = sc.nextDouble();

        double determinant = a * d - b * c;

        if (determinant == 0) {
            throw new ArithmeticException("The system has no unique solution (determinant is zero).");
        }

        double x = (e * d - b * f) / determinant;
        double y = (a * f - e * c) / determinant;

        System.out.printf("The solution is: x = %.2f, y = %.2f\n", x, y);
        System.out.println("The solution vector is: (" + x + ", " + y + ")");

        return determinant;
    }

    public static void crossProductusingDerminates() {
        System.out.println("Enter the components of the first vector (i, j, k):");
        System.out.print("i1: ");
        double i1 = sc.nextDouble();
        System.out.print("j1: ");
        double j1 = sc.nextDouble();
        System.out.print("k1: ");
        double k1 = sc.nextDouble();

        System.out.println("Enter the components of the second vector (i, j, k):");
        System.out.print("i2: ");
        double i2 = sc.nextDouble();
        System.out.print("j2: ");
        double j2 = sc.nextDouble();
        System.out.print("k2: ");
        double k2 = sc.nextDouble();

        // Calculate the cross product using determinants
        double cross_i = j1 * k2 - k1 * j2;
        double cross_j = k1 * i2 - i1 * k2;
        double cross_k = i1 * j2 - j1 * i2;

        System.out.println("The cross product vector is: (" + cross_i + ", " + cross_j + ", " + cross_k + ")");

        System.out.printf("The cross product is: (%.2f)i + (%.2f)j + (%.2f)k\n", cross_i, cross_j, cross_k);
    }

    public static void TripleProductusingDerminates() {
        System.out.println("Enter the components of the first vector (i, j, k):");
        System.out.print("i1: ");
        double i1 = sc.nextDouble();
        System.out.print("j1: ");
        double j1 = sc.nextDouble();
        System.out.print("k1: ");
        double k1 = sc.nextDouble();

        System.out.println("Enter the components of the second vector (i, j, k):");
        System.out.print("i2: ");
        double i2 = sc.nextDouble();
        System.out.print("j2: ");
        double j2 = sc.nextDouble();
        System.out.print("k2: ");
        double k2 = sc.nextDouble();

        System.out.println("Enter the components of the third vector (i, j, k):");
        System.out.print("i3: ");
        double i3 = sc.nextDouble();
        System.out.print("j3: ");
        double j3 = sc.nextDouble();
        System.out.print("k3: ");
        double k3 = sc.nextDouble();

        // Calculate the scalar triple product using determinants
        double determinant = i1 * (j2 * k3 - k2 * j3) - j1 * (i2 * k3 - k2 * i3) + k1 * (i2 * j3 - j2 * i3);
        System.out.println(i1 + " * (" + j2 + " * " + k3 + " - " + k2 + " * " + j3 + ") - " +
                           j1 + " * (" + i2 + " * " + k3 + " - " + k2 + " * " + i3 + ") + " +
                           k1 + " * (" + i2 + " * " + j3 + " - " + j2 + " * " + i3 + ")");

        System.out.printf("The scalar triple product is: %.2f\n", determinant);
    }

    // ---------------------------------------------------------------//
    //                      helper methods                            //
    // ---------------------------------------------------------------//

    private static void print2by2MatrixFormat() {
        String a="a",b="b",c="c",d="d";
        System.out.println("The 2x2 matrix format is:");
        System.out.printf("| %s  %s |\n", a, b);
        System.out.printf("| %s  %s |\n", c, d);
    }

    private static void printCarmerRuleFormat() {
        String a="a",b="b",c="c",d="d",e="e",f="f";
        System.out.println("The 2x2 matrix format is:");
        System.out.printf("| %s  %s |   | %s |\n", a, b, e);
        System.out.printf("| %s  %s | * | %s |\n", c, d, f);

        System.out.println(BOLD+"Cramer's rule is another method for solving square"+RESET);
        System.out.println(BOLD+"systems of linear equations. It uses determinants,"+RESET);
        System.out.println(BOLD+"but for larger systems it is generally less efficient"+RESET);
        System.out.println(BOLD+"than Gaussian elimination."+RESET);
            }

}



