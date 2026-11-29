import java.util.InputMismatchException;
import java.util.Scanner;

public class Matrix {


    private int rows;
    private int cols;
    private double[][] matrix;
    private static Scanner sc = new Scanner(System.in);

    public Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.matrix = new double[rows][cols];
    }

    public  static Matrix getMatrixInput(int rows, int cols) {
        Matrix matrix = new Matrix(rows, cols);
        System.out.println("Enter the elements of the matrix (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                double value = readDouble();
                matrix.setElement(i, j, value);
            }
        }
        return matrix;
    }

    public void setElement(int row, int col, double value) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            matrix[row][col] = value;
        } else {
            throw new IndexOutOfBoundsException("Index out of bounds for matrix of size " + rows + "x" + cols);
        }
    }

    public double getElement(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return matrix[row][col];
        } else {
            throw new IndexOutOfBoundsException("Index out of bounds for matrix of size " + rows + "x" + cols);
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public void printMatrix() {
        System.out.println("Matrix (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static double readDouble() {
        while (true) {
            try {
                return sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
                sc.next(); // clear the invalid input
            }
        }
    }

    public static void printMatrix(Matrix matrix) {
        System.out.println("Matrix (" + matrix.getRows() + "x" + matrix.getCols() + "):");
        for (int i = 0; i < matrix.getRows(); i++) {
            for (int j = 0; j < matrix.getCols(); j++) {
                System.out.print(matrix.getElement(i, j) + "\t");
            }
            System.out.println();
        }
    }
    // =============================================================================//                                                                        //
    //                                         Matrix Operations                    // 
    // =============================================================================//                                                                       //


    public static Matrix addMatrices(Matrix m1, Matrix m2) {
        if (m1.getRows() != m2.getRows() || m1.getCols() != m2.getCols()) {
            throw new IllegalArgumentException("Matrices must have the same dimensions for addition.");
        }

        Matrix result = new Matrix(m1.getRows(), m1.getCols());
        for (int i = 0; i < m1.getRows(); i++) {
            for (int j = 0; j < m1.getCols(); j++) {
                result.setElement(i, j, m1.getElement(i, j) + m2.getElement(i, j));
            }
        }
        return result;
    }

    public static Matrix subtractMatrices(Matrix m1, Matrix m2) {
        if (m1.getRows() != m2.getRows() || m1.getCols() != m2.getCols()) {
            throw new IllegalArgumentException("Matrices must have the same dimensions for subtraction.");
        }

        Matrix result = new Matrix(m1.getRows(), m1.getCols());
        for (int i = 0; i < m1.getRows(); i++) {
            for (int j = 0; j < m1.getCols(); j++) {
                result.setElement(i, j, m1.getElement(i, j) - m2.getElement(i, j));
            }
        }
        return result;
    }

    public static Matrix multiplyMatrices(Matrix m1, Matrix m2) {
        if (m1.getCols() != m2.getRows()) {
            throw new IllegalArgumentException("Number of columns of the first matrix must be equal to the number of rows of the second matrix for multiplication.");
        }

        Matrix result = new Matrix(m1.getRows(), m2.getCols());
        for (int i = 0; i < m1.getRows(); i++) {
            for (int j = 0; j < m2.getCols(); j++) {
                double sum = 0;
                for (int k = 0; k < m1.getCols(); k++) {
                    sum += m1.getElement(i, k) * m2.getElement(k, j);
                }
                result.setElement(i, j, sum);
            }
        }
        return result;
    }


    public static Matrix scalarMultiply(Matrix m, double scalar) {
        Matrix result = new Matrix(m.getRows(), m.getCols());
        for (int i = 0; i < m.getRows(); i++) {
            for (int j = 0; j < m.getCols(); j++) {
                result.setElement(i, j, m.getElement(i, j) * scalar);
            }
        }
        return result;
    }

    public static Matrix transpose(Matrix m) {
        Matrix result = new Matrix(m.getCols(), m.getRows());
        for (int i = 0; i < m.getRows(); i++) {
            for (int j = 0; j < m.getCols(); j++) {
                result.setElement(j, i, m.getElement(i, j));
            }
        }
        return result;
    }

    public static boolean areInverses(Matrix m1, Matrix m2) {
        if (m1.getRows() != m2.getCols() || m1.getCols() != m2.getRows()) {
            return false; // Inverse matrices must be square and of the same size
        }

        Matrix product = multiplyMatrices(m1, m2);
        Matrix identity = new Matrix(m1.getRows(), m1.getCols());

        // Create an identity matrix
        for (int i = 0; i < identity.getRows(); i++) {
            for (int j = 0; j < identity.getCols(); j++) {
                if (i == j) {
                    identity.setElement(i, j, 1);
                } else {
                    identity.setElement(i, j, 0);
                }
            }
        }

        // Check if the product is equal to the identity matrix
        for (int i = 0; i < product.getRows(); i++) {
            for (int j = 0; j < product.getCols(); j++) {
                if (product.getElement(i, j) != identity.getElement(i, j)) {
                    return false;
                }
            }
        }

        return true;
    }
}
