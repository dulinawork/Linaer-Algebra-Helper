import java.util.InputMismatchException;
import java.util.Scanner;

public class Week5 {



    private static final String BOLD = "\u001B[1m";   // use to make the following text bold
    private static final String RESET = "\u001B[0m"; // use to reset the text style to normal in terminal
    private static Scanner sc = new Scanner(System.in);

    public static void run() {
        int choice;

        do {
            printMenu();
            choice = readInt();
            System.out.println();

            switch (choice) {
                case 1: 
                    System.out.println(BOLD + "Gaussian Elimination" + RESET);
                    System.out.println("=====================Rules to follow=====================");
                    System.out.println("1> We can Multiply a row by a non-zero scalar.");
                    System.out.println("2> We can swap two rows.");
                    System.out.println("3> We can add a multiple of one row to another row.\n");

                    System.out.print("Enter the number of rows: ");
                    int rows = readInt();
                    System.out.print("Enter the number of columns: ");
                    int cols = readInt();

                    AugmentedMatrix augmentedMatrix = new AugmentedMatrix(rows, cols);

                    System.out.println("Enter the elements of the augmented matrix (" + rows + "x" + cols + "):");
                    getArgumentInput(augmentedMatrix);
                    GaussianElimination(augmentedMatrix, rows, cols);  
                    break;

                case 2:
                    System.out.print("Enter the number of rows: ");
                    int row = readInt();
                    System.out.print("Enter the number of columns: ");
                    int col = readInt();
                    Matrix matrix = Matrix.getMatrixInput(row, col);
                    calculateRank(matrix);
                    break;

                case 3:
                    System.out.print("Enter the number of rows: ");
                    int augRows = readInt();
                    System.out.print("Enter the number of columns: ");
                    int augCols = readInt();
                    AugmentedMatrix augmentedMatrix1 = new AugmentedMatrix(augRows, augCols);
                    System.out.println("Enter the elements of the augmented matrix (" + augRows + "x" + augCols + "):");
                    getArgumentInput(augmentedMatrix1);
                    break;

                case 4:
                    checkLinearIndependence();
                    break;

                case 0:
                    System.out.println("Returning to the main menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Enter a number from 0 to 10.");
            }

        } while (choice != 0);
    }

    // ---------------------------------------------------------------
    // Menu
    // ---------------------------------------------------------------
    private static void printMenu() {
        System.out.println("\n==============================================");
        System.out.println("   WEEK 5 - Systems of Linear Equations & Guassian Elimination");
        System.out.println("================================================");
        System.out.println("  1.  Gussian Elimination");
        System.out.println("  2.  Calculate Rank of a Matrix");
        System.out.println("  3.  Calculate Rank of an Augmented Matrix");
        System.out.println("  4.  Check if a matrix is Linear Independent");
        System.out.println("  0.  ");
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

    private static double readDouble() {
        while (true) {
            try {
                double value = sc.nextDouble();
                sc.nextLine(); // consume newline
                return value;
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Enter a number: ");
                sc.nextLine(); // clear invalid input
            }
        }
    }

    
    // -----------------------------------calculatoins --------------------------- //

    public static void GaussianElimination(AugmentedMatrix augmentedMatrix,int rows, int cols) {

        boolean exit = true;
        while (exit ==true) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Multiply a row by a non-zero scalar");
            System.out.println("2. Swap two rows");
            System.out.println("3. Add a multiple of one row to another row");
            System.out.println("4. Display the current augmented matrix");
            System.out.println("0. Exit");

            int operation = readInt();

            switch (operation) {
                case 1:
                    // Multiply a row by a non-zero scalar
                    System.out.print("Enter the row number to multiply (1 to " + rows + "): ");
                    int rowToMultiply = readInt() - 1;
                    System.out.print("Enter the non-zero scalar: ");
                    double scalar = readDouble();
                    if (scalar == 0) {
                        System.out.println("Scalar cannot be zero.");
                        break;
                    }
                    for (int j = 0; j < cols; j++) {
                        double currentValue = augmentedMatrix.getElement(rowToMultiply, j);
                        augmentedMatrix.setElement(rowToMultiply, j, currentValue * scalar);
                    }
                    break;
                case 2:
                    // Swap two rows
                    System.out.print("Enter the first row number to swap (1 to " + rows + "): ");
                    int firstRow = readInt() - 1;
                    System.out.print("Enter the second row number to swap (1 to " + rows + "): ");
                    int secondRow = readInt() - 1;
                    for (int j = 0; j < cols; j++) {
                        double temp = augmentedMatrix.getElement(firstRow, j);
                        augmentedMatrix.setElement(firstRow, j, augmentedMatrix.getElement(secondRow, j));
                        augmentedMatrix.setElement(secondRow, j, temp);
                    }
                    break;
                case 3:
                    // Add a multiple of one row to another row
                    System.out.print("Enter the source row number (1 to " + rows + "): ");
                    int sourceRow = readInt() - 1;
                    System.out.print("Enter the target row number (1 to " + rows + "): ");
                    int targetRow = readInt() - 1;
                    System.out.print("Enter the multiple: ");
                    double multiple = readDouble();
                    for (int j = 0; j < cols; j++) {
                        double newValue = augmentedMatrix.getElement(targetRow, j) + multiple * augmentedMatrix.getElement(sourceRow, j);
                        augmentedMatrix.setElement(targetRow, j, newValue);
                    }
                    break;

                case 4:
                    AugmentedMatrix.printAugmentedMatrix(augmentedMatrix);
                    break;

                case 0:
                    exit = false;
                    break;
                

            }
        }
    


    }

    public static void checkLinearIndependence() {

        System.out.println("Checking Linear Independence of the matrix:");
        System.out.println("Case 1 : r(A) = r(A|b) = n  => Unique Solution => "+BOLD+"Linearly Independent"+RESET);
        System.out.println("Case 2 : r(A) = r(A|b) < n  => Infinite Solutions => "+BOLD+"Linearly Dependent"+RESET);
        System.out.println("Case 3 : r(A) < r(A|b)  => No Solution => "+BOLD+"Linearly Dependent"+RESET);

        System.out.println("================================================");
        System.out.println(BOLD+"create the augmented matrix (A|b)"+RESET);
        System.out.println("Where the last column is the argument vector b, and the rest of the columns are the matrix A.\n");

        System.out.print("Enter the number of rows: ");
        int rows = readInt();
        System.out.print("Enter the number of columns: ");
        int cols = readInt();

        AugmentedMatrix augmentedMatrix = new AugmentedMatrix(rows, cols);

        System.out.println("Enter the elements of the augmented matrix (" + rows + "x" + cols + "):");
        getArgumentInput(augmentedMatrix);
    
        int rankA = CalculateArgumentRank(augmentedMatrix);
        int randkAugmented = CalculateArgumentRank(augmentedMatrix);
        System.out.println("Rank of the matrix A: " + rankA);
        System.out.println("Rank of the augmented matrix (A|b): " + randkAugmented);

        System.out.println("COMPARING RANKS TO CHECK LINEAR INDEPENDENCE...");

        if (rankA == randkAugmented && rankA == cols - 1) {
            System.out.println(BOLD+"The matrix is Linearly Independent."+RESET);
        } else {
            System.out.println(BOLD+"The matrix is Linearly Dependent."+RESET);
        }


        

    }

    

    public static void calculateRank(Matrix matrix) {
        int rows = matrix.getRows();
        int cols = matrix.getCols();
        int rank = 0;

        for (int i = 0; i < rows; i++) {
            boolean nonZeroRow = false;
            for (int j = 0; j < cols; j++) {
                if (matrix.getElement(i, j) != 0) {
                    nonZeroRow = true;
                    break;
                }
            }
            if (nonZeroRow) {
                rank++;
            }
        }

        System.out.println("The rank of the matrix is: " + rank);
    }


    public static int CalculateArgumentRank(AugmentedMatrix augmentedMatrix) {
        int rows = augmentedMatrix.getRows();
        int cols = augmentedMatrix.getCols();
        int rank = 0;

        for (int i = 0; i < rows; i++) {
            boolean nonZeroRow = false;
            for (int j = 0; j < cols; j++) {
                if (augmentedMatrix.getElement(i, j) != 0) {
                    nonZeroRow = true;
                    break;
                }
            }
            if (nonZeroRow) {
                rank++;
            }
        }

        return rank;
    }


    public static void getArgumentInput(AugmentedMatrix augmentedMatrix) {
        int rows = augmentedMatrix.getRows();
        int cols = augmentedMatrix.getCols();

        System.out.println("Enter the elements of the augmented matrix (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (j == cols - 1) {
                    System.out.println("Enter the argument for the " + (i + 1) + " row of the augmented matrix: ");
                }
                double value = readDouble();
                augmentedMatrix.setElement(i, j, value);
            }
        }
    }


   
   
   
    

    
}
