class Solution {
    int extra = 1;

    public void setZeroes(int[][] matrix) {
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[0].length; c++) {
                if (matrix[r][c] == 0) {
                    if (c == 0) {
                        extra = 0;
                    } else {
                        matrix[0][c] = 0;
                    }
                    matrix[r][0] = 0;
                }
            }
        }

        
        
        for (int r = 1; r < matrix[0].length; r++) {
            if(matrix[0][r]==0){
                for(int c=1;c<matrix.length;c++){
                    matrix[c][r]=0;
                }
            }
        }

        System.out.println(extra+"   78");

         for (int r = 0; r < matrix.length; r++) {
            if(matrix[r][0]==0){
                for(int c=1;c<matrix[0].length;c++){
                    matrix[r][c]=0;
                }
            }
        }

        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[0].length; c++) {
                System.out.print(matrix[r][c]+" ");
    }
    System.out.println();
        }
        if(extra==0){
            for(int c=0;c<matrix.length;c++){
                matrix[c][0]=0;
            }
        }

    for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[0].length; c++) {
                System.out.print(matrix[r][c]+" ");
    }
    System.out.println();
}
    }
}

