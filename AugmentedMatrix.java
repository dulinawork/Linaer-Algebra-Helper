public class AugmentedMatrix {


    private int rows;
    private int cols;
    private double[][] augmentedMatrix;

    public AugmentedMatrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.augmentedMatrix = new double[rows][cols];
    }

    public void setElement(int row, int col, double value) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            augmentedMatrix[row][col] = value;
        } else {
            throw new IndexOutOfBoundsException("Index out of bounds for augmented matrix of size " + rows + "x" + cols);
        }
    }
    public double getElement(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return augmentedMatrix[row][col];
        } else {
            throw new IndexOutOfBoundsException("Index out of bounds for augmented matrix of size " + rows + "x" + cols);
        }
    }

    public static void printAugmentedMatrix(AugmentedMatrix augmentedMatrix) {
        int rows = augmentedMatrix.getRows();
        int cols = augmentedMatrix.getCols();

        System.out.println("Augmented Matrix (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(augmentedMatrix.getElement(i, j) + "\t");
            }
            System.out.println();
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }
}
