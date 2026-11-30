import java.util.InputMismatchException;
import java.util.Scanner;

public class Week6 {

    private static AugmentedMatrix homogeneousSystem;
    private static int rows;
    private static int cols;
    private static Scanner sc = new Scanner(System.in);

    private static final String BOLD = "\u001B[1m";   // use to make the following text bold
    private static final String RESET = "\u001B[0m"; // use to reset the text style to normal in terminal

    public static void run() {
        int choice;

        do {
            printMenu();
            choice = readInt();
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.print("Enter the number of equations (rows): ");
                    rows = readPositiveInt();
                    System.out.print("Enter the number of variables (columns): ");
                    cols = readPositiveInt();

                    homogeneousSystem = new AugmentedMatrix(rows, cols + 1); // +1 for the augmented column
                    getHomogeneousSystem(homogeneousSystem, rows, cols);
                    AugmentedMatrix.printAugmentedMatrix(homogeneousSystem);
                    break;

                case 2:
                    if (homogeneousSystem == null) {
                        System.out.println("Please create a homogeneous system first (option 1).");
                    } else {
                        Week5.GaussianElimination(homogeneousSystem, rows, cols);
                    }
                    break;
                case 3:
                    if (homogeneousSystem == null) {
                        System.out.println("Please create a homogeneous system first (option 1).");
                    } else {
                        reduceRowEchelonForm(homogeneousSystem, rows, cols);
                    }
                    break;
                case 4:
                    System.out.print("Enter the number of equations (rows): ");
                    int row = readPositiveInt();
                    System.out.print("Enter the number of variables (columns): ");
                    int col = readPositiveInt();

                    Matrix matrix=Matrix.getMatrixInput(row, col);
                    calculateInverse( matrix, rows, cols);
                    break;

                case 0:
                    System.out.println("Returning to the main menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Enter a number from 0 to 4.");
            }

        } while (choice != 0);
    }

    // ---------------------------------------------------------------
    // Menu
    // ---------------------------------------------------------------
    private static void printMenu() {
        System.out.println("\n================================================");
        System.out.println("   WEEK 6 - Vectors & Introduction to Matrices");
        System.out.println("================================================");
        System.out.println("  1.  Get Homogeneous System");
        System.out.println("  2.  Gaussian Elimination on the Homogeneous System");
        System.out.println("  3.  Reduce Row Echelon Form (REF) of a Matrix");
        System.out.println("  4.  Calculating Inverse of a Matrix");
        System.out.println("  0.  Return to Main Menu");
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

    // Matrix sizes must be at least 1
    private static int readPositiveInt() {
        int value = readInt();
        while (value <= 0) {
            System.out.print("Enter a number greater than 0: ");
            value = readInt();
        }
        return value;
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

    //=================================================================//
    //     calculations for week 6                                     //
    //=================================================================//
    

    private static void getHomogeneousSystem(AugmentedMatrix matrix, int rows, int cols) {
        System.out.println("Enter the coefficients for each equation:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("Element at row %d, column %d: ", i + 1, j + 1);
                matrix.setElement(i, j, readDouble());
            }
            matrix.setElement(i, cols, 0); // constant is always 0
        }
    }

    private static void reduceRowEchelonForm(AugmentedMatrix matrix, int rows, int cols) {

        System.out.println("Reducing to Row Echelon Form (REF)...");


        System.out.println(BOLD + "Gauss-Jordan Method" + RESET);
        System.out.println("Converts a matrix into Reduced Row Echelon Form (RREF).");
        System.out.println();
        System.out.println(BOLD + "RREF Rules:" + RESET);
        System.out.println("1. All pivots are 1.");
        System.out.println("2. Pivot columns contain only zeros elsewhere.");
        System.out.println("3. Pivots move right as you go down rows.");
        System.out.println("4. Zero rows are at the bottom.");

        while(!isReducedRowEchelonForm(matrix)){
            
            Week5.GaussianElimination(matrix, rows, cols);
            AugmentedMatrix.printAugmentedMatrix(matrix);
        }


    }

    private static final double EPSILON = 1e-9;   // put this at class level

    private static boolean isReducedRowEchelonForm(AugmentedMatrix matrix) {
        int rowCount = matrix.getRows();
        int colCount = matrix.getCols();

        int previousPivot = -1;
        boolean foundZeroRow = false;

        for (int i = 0; i < rowCount; i++) {
            // Find the first nonzero entry in this row
            int pivot = 0;
            while (pivot < colCount && Math.abs(matrix.getElement(i, pivot)) < EPSILON) {
                pivot++;
            }

            if (pivot == colCount) {
                foundZeroRow = true;
            } else {
                // Rule 1: no nonzero row can come after a zero row
                if (foundZeroRow) {
                    return false;
                }

                // Rule 2: the pivot must be 1
                if (Math.abs(matrix.getElement(i, pivot) - 1) >= EPSILON) {
                    return false;
                }

                // Rule 3: the pivot must move to the right
                if (pivot <= previousPivot) {
                    return false;
                }

                // Rule 4: all other entries in the pivot column must be 0
                for (int k = 0; k < rowCount; k++) {
                    if (k != i && Math.abs(matrix.getElement(k, pivot)) >= EPSILON) {
                        return false;
                    }
                }

                previousPivot = pivot;
            }
        }

        return true;
    }


    private static void calculateInverse(Matrix matrix, int rows, int cols) {
        IdentityMatrix identityMatrix = new IdentityMatrix(rows, cols);

        boolean exit = true;
        while (exit ==true) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Multiply a row by a non-zero scalar");
            System.out.println("2. Swap two rows");
            System.out.println("3. Add a multiple of one row to another row");
            System.out.println("4. Display the current augmented matrix and Identitiy matrix");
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
                        double currentValue = matrix.getElement(rowToMultiply, j);
                        matrix.setElement(rowToMultiply, j, currentValue * scalar);

                        //do the same for the identity matrix
                        double identityValue = identityMatrix.getElement(rowToMultiply, j);
                        identityMatrix.setElement(rowToMultiply, j, identityValue * scalar);
                    }
                    break;
                case 2:
                    // Swap two rows
                    System.out.print("Enter the first row number to swap (1 to " + rows + "): ");
                    int firstRow = readInt() - 1;
                    System.out.print("Enter the second row number to swap (1 to " + rows + "): ");
                    int secondRow = readInt() - 1;
                    for (int j = 0; j < cols; j++) {
                        double temp = matrix.getElement(firstRow, j);
                        matrix.setElement(firstRow, j, matrix.getElement(secondRow, j));
                        matrix.setElement(secondRow, j, temp);

                        ///do the same for the identity matrix
                        double tempIdentity = identityMatrix.getElement(firstRow, j);
                        identityMatrix.setElement(firstRow, j, identityMatrix.getElement(secondRow, j));
                        identityMatrix.setElement(secondRow, j, tempIdentity);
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
                        double newValue = matrix.getElement(targetRow, j) + multiple * matrix.getElement(sourceRow, j);
                        matrix.setElement(targetRow, j, newValue);

                        //do the same for the identity matrix
                        double newIdentityValue = identityMatrix.getElement(targetRow, j) + multiple * identityMatrix.getElement(sourceRow, j);
                        identityMatrix.setElement(targetRow, j, newIdentityValue);
                    }
                    break;

                case 4:
                    matrix.printMatrix();
                    System.out.println("Current state of the identity matrix:");
                    identityMatrix.printIdentityMatrix();
                    
                    break;

                case 0:
                    exit = false;
                    break;
                

            }
        }




    }
}

