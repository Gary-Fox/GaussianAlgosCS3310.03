public class MainClass {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
    public static int[][] multiplyMatrix(int[][] a, int[][] b) {
    int n = a.length;   //  n is size of the two inputted matrices
    int[][] c = new int[n][n];  //  c is new matrix for a*b cross product

    //  classical matrix algorithm
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            c[i][j] = 0;
            for (int k = 0; k < n; k++) {
                c[i][j] += a[i][k] * b[k][j];
            }
        }
    }
     return c;
    }
}