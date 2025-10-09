public class MainClass {
    public static void main(String[] args) {
        int[][] A = {
                { 2, 0, -1, 6 },
                { 3, 7, 8, 0 },
                { -5, 1, 6, -2 },
                { 8, 0, 1, 7 }
        };
        int[][] B = {
                { 0, 1, 6, 3 },
                { -2, 8, 7, 1 },
                { 2, 0, -1, 0 },
                { 9, 1, 6, -2 }
        };

        int[][] classical = multiplyMatrix(A, B);
        System.out.println("Classical result:");
        printMatrix(classical);

        int[][] C = multiplyMatrixDivideAndConquer(A, B);
        System.err.println('\n');
        System.out.println("Divide-and-Conquer result:");
        printMatrix(C);

        //Comment out the line below, for testing purposes only
       // long timeStart = System.nanoTime();
        
        int[][] strassenResult = strassen(A, B);
        System.err.println('\n');
        System.out.println("Strassen's result:");
        printMatrix(strassenResult);
       
        //Runtime duration tests, to be commented out later
       /* long timeEnd = System.nanoTime();
        long duration = timeEnd - timeStart;
        System.out.println("Strassen's algorithm took " + duration + " nanoseconds.");
         */
    }

    // classical matrix algorithm
    public static int[][] multiplyMatrix(int[][] a, int[][] b) {
        int n = a.length;
        int[][] c = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int sum = 0;
                for (int k = 0; k < n; k++) {
                    sum += a[i][k] * b[k][j];
                }
                c[i][j] = sum;
            }
        }
        return c;
    }

    // Naive divide-and-conquer
    public static int[][] multiplyMatrixDivideAndConquer(int[][] A, int[][] B) {
        return dac(A, B);
    }

    private static int[][] dac(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n];
        if (n == 1) { // base case
            C[0][0] = A[0][0] * B[0][0];
            return C;
        }
        int m = n / 2;

        // split A
        int[][] A11 = subMatrix(A, 0, 0, m);
        int[][] A12 = subMatrix(A, 0, m, m);
        int[][] A21 = subMatrix(A, m, 0, m);
        int[][] A22 = subMatrix(A, m, m, m);

        // split B
        int[][] B11 = subMatrix(B, 0, 0, m);
        int[][] B12 = subMatrix(B, 0, m, m);
        int[][] B21 = subMatrix(B, m, 0, m);
        int[][] B22 = subMatrix(B, m, m, m);

        // C blocks
        int[][] C11 = add(dac(A11, B11), dac(A12, B21));
        int[][] C12 = add(dac(A11, B12), dac(A12, B22));
        int[][] C21 = add(dac(A21, B11), dac(A22, B21));
        int[][] C22 = add(dac(A21, B12), dac(A22, B22));

        // join
        setSubMatrix(C, C11, 0, 0);
        setSubMatrix(C, C12, 0, m);
        setSubMatrix(C, C21, m, 0);
        setSubMatrix(C, C22, m, m);

        return C;
    }

    //Strassen's algorithm
    private static int[][] strassen(int[][] A, int[][] B) 
    {
        int n = A.length;
        int[][] C = new int[n][n];
        if (n == 1)
        { // base case
            C[0][0] = A[0][0] * B[0][0];
            return C;
        }
        int m = n / 2;

        // split A
        int[][] A11 = subMatrix(A, 0, 0, m);
        int[][] A12 = subMatrix(A, 0, m, m);
        int[][] A21 = subMatrix(A, m, 0, m);
        int[][] A22 = subMatrix(A, m, m, m);

        // split B
        int[][] B11 = subMatrix(B, 0, 0, m);
        int[][] B12 = subMatrix(B, 0, m, m);
        int[][] B21 = subMatrix(B, m, 0, m);
        int[][] B22 = subMatrix(B, m, m, m);

        // P matrices
        int[][] P1 = strassen(A11, subtract(B12, B22));
        int[][] P2 = strassen(add(A11, A12), B22);
        int[][] P3 = strassen(add(A21, A22), B11);
        int[][] P4 = strassen(A22, subtract(B21, B11));
        int[][] P5 = strassen(add(A11, A22), add(B11, B22)); 
        int[][] P6 = strassen(subtract(A21, A11), add(B11, B12));
        int[][] P7 = strassen(subtract(A12, A22), add(B21, B22));

        // C blocks
        int[][] C11 = add(subtract(add(P5, P4), P2), P7);
        int[][] C12 = add(P1, P2);
        int[][] C21 = add(P3, P4);
        int[][] C22 = add(add(subtract(P5, P3), P1), P6);
        
        // join
        setSubMatrix(C, C11, 0, 0);
        setSubMatrix(C, C12, 0, m);
        setSubMatrix(C, C21, m, 0);
        setSubMatrix(C, C22, m, m);
        return C;
    }

    // helpers
    private static int[][] add(int[][] X, int[][] Y) {
        int n = X.length;
        int[][] R = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                R[i][j] = X[i][j] + Y[i][j];
            }
        }
        return R;
    }

    // helper for Strassen's algorithm
    private static int[][] subtract(int[][] X, int[][] Y) {
        int n = X.length;
        int[][] R = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                R[i][j] = X[i][j] - Y[i][j];
            }
        }
        return R;
    }

    private static int[][] subMatrix(int[][] M, int row, int col, int size) {
        int[][] S = new int[size][size];
        for (int i = 0; i < size; i++) {
            System.arraycopy(M[row + i], col, S[i], 0, size);
        }
        return S;
    }

    private static void setSubMatrix(int[][] C, int[][] P, int row, int col) {
        int size = P.length;
        for (int i = 0; i < size; i++) {
            System.arraycopy(P[i], 0, C[row + i], col, size);
        }
    }

    private static void printMatrix(int[][] M) {
        for (int[] r : M) {
            for (int j = 0; j < r.length; j++) {
                System.out.print(r[j]);
                if (j + 1 < r.length)
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}