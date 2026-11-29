public class Determinant {

    private int square;
    private int [][]determinant;

    public  Determinant (int square){
        this.square=square;
        this.determinant=new int [square][square];


    }

    public void printDeterminat(){

        for (int i=0 ; i< square; i++){
            for (int j =0 ; j <square;j ++){
                System.out.print(determinant[i][j]+" ");
            }
            System.out.println();
        }
    }
    
   public void getSquare(int square){
        this.square=square;
    }

    public int calculateDeterminantValue() {
        if (square == 1) {
            return determinant[0][0];
        }

        if (square == 2) {
            return determinant[0][0] * determinant[1][1]
                - determinant[0][1] * determinant[1][0];
        }

        int total = 0;

        for (int i = 0; i < square; i++) {
            int[][] subDeterminant = new int[square - 1][square - 1];

            for (int j = 0; j < square - 1; j++) {
                for (int k = 0; k < square - 1; k++) {
                    int sourceColumn = (k < i) ? k : k + 1;
                    subDeterminant[j][k] = determinant[j + 1][sourceColumn];
                }
            }

            Determinant subDet = new Determinant(square - 1);
            subDet.determinant = subDeterminant;

            int sign = (i % 2 == 0) ? 1 : -1;
            total += sign * determinant[0][i]
                        * subDet.calculateDeterminantValue();
        }

        return total;
    }
    
}
