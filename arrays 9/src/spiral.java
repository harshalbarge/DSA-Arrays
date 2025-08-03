import java.util.Scanner;

public class spiral {

    static void printarr(int[][] arr) {
        System.out.println("Matrix:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void printspiralorder(int[][] arr, int r, int c) {
        int count = 0;
        int total = r * c;
        int topRow = 0, bottomRow = r - 1;
        int leftCol = 0, rightCol = c - 1;

        System.out.println("Spiral Order:");
        while (count < total) {
            // Left to right
            for (int j = leftCol; j <= rightCol && count < total; j++) {
                System.out.print(arr[topRow][j] + " ");
                count++;
            }
            topRow++;

            // Top to bottom
            for (int i = topRow; i <= bottomRow && count < total; i++) {
                System.out.print(arr[i][rightCol] + " ");
                count++;
            }
            rightCol--;

            // Right to left
            for (int j = rightCol; j >= leftCol && count < total; j--) {
                System.out.print(arr[bottomRow][j] + " ");
                count++;
            }
            bottomRow--;

            // Bottom to top
            for (int i = bottomRow; i >= topRow && count < total; i--) {
                System.out.print(arr[i][leftCol] + " ");
                count++;
            }
            leftCol++;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input dimensions
//        System.out.print("Enter number of rows: ");
//        int r = sc.nextInt();
//        System.out.print("Enter number of columns: ");
//        int c = sc.nextInt();
//
//        // Input matrix elements
//        int[][] arr = new int[r][c];
//        System.out.println("Enter matrix elements:");
//        for (int i = 0; i < r; i++) {
//            for (int j = 0; j < c; j++) {
//                arr[i][j] = sc.nextInt();
//            }
//        }

//        printarr(arr);
//        printspiralorder(arr, r, c);


        // question:- given integer n generate a matrix of n*n in spiral order
        int n= sc.nextInt();
        sc.close();
        int ans=n*n;
        int[][]arr=new int[n][n];
        int count=0;
        int toprow=0;
        int leftcol=0;
        int bottomrow=n-1;
        int rightcol=n-1;
        while(count<ans){
            //leftcol to rightcol mahanje j move hoil ani toprow constant
            for(int j=leftcol;j<=bottomrow;j++){
                count++;
                arr[toprow][j]=count;
            }
            toprow++;
            //toprow to bottom row jaichay mahanje rightcol constant ani row jatil varna khali
            for(int i=toprow;i<=bottomrow;i++){
                count++;
                arr[i][rightcol]=count;
            }
            rightcol--;
            // rightcolto leftcol jaichay ani bottom row constant rahatil

            for(int j=rightcol;j>=leftcol;j-- ){
                count++;
                arr[bottomrow][j]=count;
            }bottomrow--;
//            bottomrow to toprow jaichay so leftcol constant rahil
            for(int i=bottomrow;i>=toprow;i--){
                count++;
                arr[i][leftcol]=count;
            }leftcol++;


        }

        printspiralorder(arr,5,5);
printarr(arr);

    }
}
