public class multiarr1 {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 5, 7},
                {3, 7, 9},
                {5, 6, 1}
        };
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
