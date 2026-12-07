class Solution {
    public void setZeroes(int[][] matrix) {

        int [][] copy = new int[matrix.length][matrix[0].length];

        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                copy[i][j]=matrix[i][j];
            }
        }
        
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){

                if(copy[i][j]==0){
                    for(int m=0;m<matrix[0].length;m++){
                        matrix[i][m]=0;
                    }
                    for(int m=0;m<matrix.length;m++){
                        matrix[m][j]=0;
                    }
                }

            }
        }
    }
}