public class tarnsport {
    public static void main(String[] args){
        int[][] matrix = {
            {3, 8, 3},
            {7, 6, 2}
        };
        int rows = matrix.length;
        int columns = matrix[0].length;

        int[][] transpose = new int[columns][rows];

        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                transpose[j][i] = matrix[i][j];
            }System.out.println();
        }
        System.out.println("Transpose matrix:");
        for(int i=0; i<columns; i++){
            for(int j=0; j<rows; j++){
                System.out.print(transpose[i][j] + " ");
            }System.out.println();
        }
            for(int i=0; i<columns; i++){
                for(int j=0; j<rows; j++){
                    System.out.print(transpose[j][i] + " ");
                }
                System.out.println();
            }
        }
    }
    