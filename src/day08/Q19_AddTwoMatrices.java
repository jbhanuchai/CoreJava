package day08;

import java.util.Arrays;
public class Q19_AddTwoMatrices {
    public static void main(String[] args) {
        int[][] matrix1 = {{1,2,3},{4,5,6}};
        int[][] matrix2 = {{7,8,9},{10,11,12}};
        int rows = matrix1.length;
        int columns = matrix1[0].length;
        int[][] result = new int[rows][columns];
        for(int i=0;i<rows;i++){
            for (int j=0;j<columns;j++){
                result[i][j] = matrix1[i][j]+matrix2[i][j];
            }
        }
        System.out.println("First matrix:");
        for(int[] row : matrix1){
            System.out.println(Arrays.toString(row));
        }
        System.out.println("Second matrix:");
        for(int[] row : matrix2){
            System.out.println(Arrays.toString(row));
        }
        System.out.println("Resultant matrix after addition:");
        for (int[] row : result){
            System.out.println(Arrays.toString(row));
        }
    }
}
