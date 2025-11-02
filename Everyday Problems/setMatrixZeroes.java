import java.util.Arrays;

public class setMatrixZeroes {
    public static void main(String[] args) {
       int[][] matrix = {{1,1,1},{1,0,1},{1,1,1}};
       setZeroes(matrix);
        System.out.println(Arrays.toString(matrix));
    }
    public static void setZeroes(int[][] matrix) {
        // see solution
        // tc(n*m) sc (1)
        int n = matrix.length;
        int m = matrix[0].length;
        boolean flag1 = false; boolean flag2= false;
        for(int i=0; i<n; i++){
            if(matrix[i][0]==0) flag1 = true;
        }
        for(int j=0; j<m; j++){
            if(matrix[0][j]==0) flag2 = true;
        }

        for(int i=1; i<n; i++){
            for(int j=1; j<m; j++){
                if(matrix[i][j]==0){
                    matrix[i][0] = matrix[0][j] = 0;
                }
            }
        }

        for(int i=1; i<n; i++){
            for(int j=1; j<m; j++){
                if(matrix[i][0]==0 || matrix[0][j]==0)
                    matrix[i][j] =0;
            }
        }

        if(flag1 == true){
            for(int i=0; i<n; i++){
                matrix[i][0] = 0;
            }
        }
        if(flag2 == true){
            for(int j=0; j<m; j++){
                matrix[0][j] = 0;
            }
        }
    }
}
