public class HomogeneousSystem {

    public Matrix getHomogeneousSystem(Matrix matrix) {
        return createHomogeneous(matrix);
    }

    private Matrix createHomogeneous(Matrix matrix) {
        Matrix result = new Matrix(matrix.getRows(), matrix.getCols() + 1);

        for (int i = 0; i < matrix.getRows(); i++) {
            for (int j = 0; j < matrix.getCols(); j++) {
                result.setElement(i, j, matrix.getElement(i, j));
            }
            result.setElement(i, matrix.getCols(), 0);
        }

        return result;
    }
}