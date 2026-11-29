import java.util.InputMismatchException;
import java.util.Scanner;

public class Week4 {

    private static Scanner sc = new Scanner(System.in);

    public static void run() {
        int choice;

        do {
            printMenu();
            choice = readInt();
            System.out.println();

            switch (choice) {
                case 1: 
        
                    CrossProduct(getVectorInput(), getVectorInput());
                    break;

                case 2:
                    System.out.print("Enter the angle between the two vectors in degrees: ");
                    int degrees = readInt();
                    LengthOfCrossProduct(getVectorInput(), getVectorInput(), degrees);
                    break;

                case 3:
                    AreaOfParallelogram(getVectorInput(), getVectorInput());
                    break;

                case 4:
                    VolumeOfParallelepiped(getVectorInput(), getVectorInput(), getVectorInput());
                    break;

                case 5:
                    MatrixAddition();
                    break;

                case 6:
                    MatrixSubtraction();
                    break;

                case 7:
                    MatrixMultiplication();
                    break;

                case 8:
                    MatrixScalarMultiplication();
                    break;

                case 9:
                    TransposeMatrix();
                    break;

                case 10:
                    inverseMatrix();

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
        System.out.println("   WEEK 4 - Vectors & Introduction to Matrices");
        System.out.println("================================================");
        System.out.println("  1.  Cross Product");
        System.out.println("  2.  Length of a*b");
        System.out.println("  3.  Area of a parallelogram = |a x b|=||a||b|sin(theta)=||a||h");
        System.out.println("  4.  Volume of a parallelepiped = |a.(b x c)|");
        System.out.println(" ------ MATRIXES -----  ");
        System.out.println("  5.  Matrix Addition");
        System.out.println("  6.  Matrix Subtraction");
        System.out.println("  7.  Matrix Multiplication");
        System.out.println("  8.  Scalar Multiplication");
        System.out.println("  9.  Transpose");
        System.out.println(" 10.  Check if 2 Matrices are Inverses");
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


    //=================================================================//
    //     calculations for week 4                                     //
    //=================================================================//
    
    public static Vector CrossProduct(Vector v1, Vector v2) {

        System.out.println("Calculating the cross product of two vectors...");

        System.out.println("NOTE: Compared to dot product which gives a scaler , cross product gives a vector that is perpendicular to the two vectors being multiplied.");

        System.out.println("The formula for cross product is : a x b = (a.2 * b.3 - a.3 * b.2)i + (a.3 * b.1 - a.1 * b.3)j + (a.1 * b.2 - a.2 * b.1)k");
        if (v1.getDimension() != 3 || v2.getDimension() != 3) {
            throw new IllegalArgumentException("Cross product is only defined for 3D vectors.");
        }


        Vector resultVector = new Vector(3);
        resultVector.setComponent(0, v1.getComponent(1) * v2.getComponent(2) - v1.getComponent(2) * v2.getComponent(1));
        resultVector.setComponent(1, v1.getComponent(2) * v2.getComponent(0) - v1.getComponent(0) * v2.getComponent(2));
        resultVector.setComponent(2, v1.getComponent(0) * v2.getComponent(1) - v1.getComponent(1) * v2.getComponent(0));

        return resultVector;
    }

    public static double LengthOfCrossProduct(Vector v1, Vector v2, double thetaDegrees) {

        System.out.println("Calculating the length of the cross product of two vectors...");

        Angle(thetaDegrees);
        System.out.println("The formula for the length of the cross product is: |a x b| = |a| * |b| * sin(theta), where theta is the angle between the two vectors.");
        

        double magnitudeA = v1.length(); // or v1.magnitude()
        double magnitudeB = v2.length(); // depending on your Vector class

        double thetaRadians = Math.toRadians(thetaDegrees);

        return magnitudeA * magnitudeB * Math.sin(thetaRadians);
    }

    public static void AreaOfParallelogram(Vector v1, Vector v2) {
        System.out.println("Calculating the area of a parallelogram formed by two vectors...");
        System.out.println("The formula for the area of a parallelogram is: Area = ||a x b|| = ||a|| * ||b|| * sin(theta) = ||a|| * h, where h is the height.");

        System.out.print("Enter the angle between the two vectors in degrees: ");
        double thetaDegrees = readInt();
        double area = LengthOfCrossProduct(v1, v2, thetaDegrees);
        parallelogramHeight(area / v1.length()); // Calculate height h = Area / ||a||

        System.out.println("The area of the parallelogram is: " + area);

    }

    public static void VolumeOfParallelepiped(Vector v1, Vector v2, Vector v3) {
        System.out.println("Calculating the volume of a parallelepiped formed by three vectors...");
        System.out.println("The formula for the volume of a parallelepiped is: Volume = |a . (b x c)|, where '.' is the dot product and 'x' is the cross product.");

        Vector crossProduct = CrossProduct(v2, v3);
        double volume = Math.abs(v1.getComponent(0) * crossProduct.getComponent(0) +
                                 v1.getComponent(1) * crossProduct.getComponent(1) +
                                 v1.getComponent(2) * crossProduct.getComponent(2));

        System.out.println("The volume of the parallelepiped is: " + volume);
    }

    public static void MatrixAddition() {

        System.out.println("Calculating the sum of two matrices...");
        System.out.println("The formula for matrix addition is: C = A + B, where C[i][j] = A[i][j] + B[i][j].\n");

        System.out.print("Matrices must have the same number of rows.\n" + //
                        "Matrices must have the same number of columns."  );
                        
        System.out.print("Enter the number of rows for the matrices  : ");
        int rows = readInt();
        System.out.print("Enter the number of columns for the matrices : ");
        int cols = readInt();   

        Matrix matrixA = Matrix.getMatrixInput(rows, cols);
        Matrix matrixB = Matrix.getMatrixInput(rows, cols);
        Matrix matrixC = Matrix.addMatrices(matrixA, matrixB);

        Matrix.printMatrix(matrixA);
        Matrix.printMatrix(matrixB);
        System.out.println("The sum of the two matrices is: ");
        Matrix.printMatrix(matrixC);

        
    }

    public static void MatrixSubtraction() {
        System.out.println("Calculating the difference of two matrices...");
        System.out.println("The formula for matrix subtraction is: C = A - B, where C[i][j] = A[i][j] - B[i][j].\n");

        System.out.print("Matrices must have the same number of rows.\n" + //
                        "Matrices must have the same number of columns."  );
                        
        System.out.print("Enter the number of rows for the matrices  : ");
        int rows = readInt();
        System.out.print("Enter the number of columns for the matrices : ");
        int cols = readInt();   

        Matrix matrixA = Matrix.getMatrixInput(rows, cols);
        Matrix matrixB = Matrix.getMatrixInput(rows, cols);
        Matrix matrixC = Matrix.subtractMatrices(matrixA, matrixB);

        Matrix.printMatrix(matrixA);
        Matrix.printMatrix(matrixB);
        System.out.println("The difference of the two matrices is: ");
        Matrix.printMatrix(matrixC);
    }

    public static void MatrixMultiplication() {
        System.out.println("Calculating the product of two matrices...");
        System.out.println("The formula for matrix multiplication is: C = A * B, where C[i][j] = sum(A[i][k] * B[k][j]) for all k.\n");

        System.out.print("For matrix multiplication, the number of columns in the first matrix must equal the number of rows in the second matrix.\n");
        
        System.out.print("Enter the number of rows for the first matrix  : ");
        int rowsA = readInt();
        System.out.print("Enter the number of columns for the first matrix : ");
        int colsA = readInt();   

        System.out.print("Enter the number of rows for the second matrix  : ");
        int rowsB = readInt();
        System.out.print("Enter the number of columns for the second matrix : ");
        int colsB = readInt();   

        if (colsA != rowsB) {
            System.out.println("Error: The number of columns in the first matrix must equal the number of rows in the second matrix.");
            return;
        }

        Matrix matrixA = Matrix.getMatrixInput(rowsA, colsA);
        Matrix matrixB = Matrix.getMatrixInput(rowsB, colsB);
        Matrix matrixC = Matrix.multiplyMatrices(matrixA, matrixB);

        Matrix.printMatrix(matrixA);
        Matrix.printMatrix(matrixB);
        System.out.println("The product of the two matrices is: ");
        Matrix.printMatrix(matrixC);
    }

    public static void MatrixScalarMultiplication() {
        System.out.println("Calculating the scalar multiplication of a matrix...");
        System.out.println("The formula for scalar multiplication is: C = k * A, where C[i][j] = k * A[i][j].\n");

        System.out.print("Enter the number of rows for the matrix  : ");
        int rows = readInt();
        System.out.print("Enter the number of columns for the matrix : ");
        int cols = readInt();   

        Matrix matrixA = Matrix.getMatrixInput(rows, cols);

        System.out.print("Enter the scalar value to multiply with the matrix: ");
        double scalar = readInt();

        Matrix matrixC = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrixC.setElement(i, j, scalar * matrixA.getElement(i, j));
            }
        }

        Matrix.printMatrix(matrixA);
        System.out.println("The result of scalar multiplication is: ");
        Matrix.printMatrix(matrixC);
    }

    public static void TransposeMatrix() {
        System.out.println("Calculating the transpose of a matrix...");
        System.out.println("The formula for transpose is: C = A^T, where C[i][j] = A[j][i].\n");

        System.out.print("Enter the number of rows for the matrix  : ");
        int rows = readInt();
        System.out.print("Enter the number of columns for the matrix : ");
        int cols = readInt();   

        Matrix matrixA = Matrix.getMatrixInput(rows, cols);
        Matrix matrixC = new Matrix(cols, rows); // Transposed dimensions

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrixC.setElement(j, i, matrixA.getElement(i, j));
            }
        }

        Matrix.printMatrix(matrixA);
        System.out.println("The transpose of the matrix is: ");
        Matrix.printMatrix(matrixC);
    }

    public static void inverseMatrix() {
        System.out.println("Calculating the inverse of a matrix...");
        System.out.println("The formula for the inverse of a matrix A is: A^(-1) such that A * A^(-1) = I, where I is the identity matrix.\n");

        System.out.print("Enter the number of rows for the matrix  : ");
        int rows = readInt();
        System.out.print("Enter the number of columns for the matrix : ");
        int cols = readInt();   

        if (rows != cols) {
            System.out.println("Error: Only square matrices can have an inverse.");
            return;
        }

        Matrix matrixA = Matrix.getMatrixInput(rows, cols);
        Matrix matrixInverse = Matrix.areInverses(matrixA, Matrix.transpose(matrixA)) ? Matrix.transpose(matrixA) : null;

        if (matrixInverse == null) {
            System.out.println("The matrix is singular and does not have an inverse.");
        } else {
            Matrix.printMatrix(matrixA);
            System.out.println("The inverse of the matrix is: ");
            Matrix.printMatrix(matrixInverse);
        }
    }
  

    //=================================================================//
    //     Helper methods                                              //
    //=================================================================//


    private static Vector getVectorInput() {
        Vector vector = new Vector(3);
        System.out.println("Enter the components of the vector (3D):");
        int value = readInt();
        vector.setComponent(0, value);
        value = readInt();
        vector.setComponent(1, value);
        value = readInt();
        vector.setComponent(2, value);
        return vector;
        
    }

    public static void Angle(double thetaDegrees) {
        System.out.println();
        System.out.println("           /");
        System.out.println("          /");
        System.out.println("      b  /");
        System.out.println("        /");
        System.out.println("       /");
        System.out.println("      / ");
        System.out.println("     /");
        System.out.println("    /   θ = " + thetaDegrees + "°");
        System.out.println("   /-----------------------> ");
        System.out.println("               a");
        System.out.println();
    }

    public static void parallelogramHeight(double h) {
        System.out.println();
        System.out.println("           /|");
        System.out.println("          / |");
        System.out.println("      b  /  |");
        System.out.println("        /   |");
        System.out.println("       /    |");
        System.out.println("      /     |  h = " + h);
        System.out.println("     /      |");
        System.out.println("    /       |");
        System.out.println("   /-----------------------> ");
        System.out.println("               a");
        System.out.println();
    }

    public static void parallelepiped() {
        System.out.println();
        System.out.println("      +--------------+");
        System.out.println("     /|             /|");
        System.out.println("    / |            / |");
        System.out.println("   +--------------+  |");
        System.out.println("   |  |           |  |");
        System.out.println("   |  +-----------|--+");
        System.out.println("   | /            | /");
        System.out.println("   |/             |/");
        System.out.println("   +--------------+");
        System.out.println();
    }

}