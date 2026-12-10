import java.util.Scanner;

public class MatrixAddition {
    public static void main(String[] args) {
        // Scanner -> input-taking class, sc -> name of the Scanner object,
        // new -> creates an object, System.in -> keyboard input
        Scanner sc = new Scanner(System.in);

        // 1. Get the matrix size from the user
        System.out.print("Enter the size of the square matrix (N): ");
        int n = sc.nextInt();

        // 2. Create the matrices
        int[][] a = new int[n][n];
        int[][] b = new int[n][n];
        int[][] sum = new int[n][n];

        // 3. Input elements for Matrix A
        System.out.println("Enter elements for Matrix A:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // 4. Input elements for Matrix B
        System.out.println("Enter elements for Matrix B:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        // 5. Add corresponding elements together
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }

        // 6. Print the final result
        System.out.println("The Sum Matrix is:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println(); // Moves to the next line for a new row
        }
        sc.close();
    }
}
