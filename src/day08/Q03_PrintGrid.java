package day08;

public class Q03_PrintGrid {
    public static void main(String[] args) {
        char[][] grid = new char[10][10];
        for (int i=0;i<grid.length;i++){
            for (int j=0;j<grid[i].length;j++){
                grid[i][j] = '-';
                System.out.print(grid[i][j]+" ");
            }
            System.out.println();
        }
    }
}
