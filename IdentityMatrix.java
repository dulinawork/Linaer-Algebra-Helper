public class IdentityMatrix {


    private int rows;;
    private int cols;
    private double[][] identityMatrix;

    public IdentityMatrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.identityMatrix = new double[rows][cols];
        createIdentityMatrix();
    }

    private void createIdentityMatrix() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == j) {
                    identityMatrix[i][j] = 1;
                } else {
                    identityMatrix[i][j] = 0;
                }
            }
        }
    }

    public double getElement(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return identityMatrix[row][col];
        } else {
            throw new IndexOutOfBoundsException("Index out of bounds for identity matrix of size " + rows + "x" + cols);
        }
    }

    public void setElement(int row, int col, double value) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            identityMatrix[row][col] = value;
        } else {
            throw new IndexOutOfBoundsException("Index out of bounds for identity matrix of size " + rows + "x" + cols);
        }
    }
    public void printIdentityMatrix() {
        System.out.println("Identity Matrix (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(identityMatrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
