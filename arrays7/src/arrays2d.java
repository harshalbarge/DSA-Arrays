import java.util.Scanner;
public class arrays2d {
    static void multiply(int[][] arr, int[][] arr1) {
        // multiplication la first matris che columns chi lenghth must be equal to second matricx chi rows chi lenghth
        int r1 = arr.length;
        int c1 = arr[0].length;
        int c2 = arr1[0].length;

        int mul[][] = new int[r1][c2];
        for (int i = 0; i < r1; i++) { // navin matrix chya row sathi
            for (int j = 0; j < c2; j++) {// navin matris chya column sathi
                for (int k = 0; k < c1; k++) {
                    mul[i][j] += (arr[i][k] * arr1[k][j]);

                }
            }
        }
        Printarray(mul);
    }


//    static void add(int[][] arr,int[][] arr1){  // addition sathi donhi pn matrix che rows ani columns same havet lenghth la
//        int n=arr.length;
//        int m=arr[0].length;
//        int[][] arr2=new int[n][m];
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr[i].length;j++){
//                arr2[i][j]=arr[i][j]+arr1[i][j];
//            }
//
//        }
//        Printarray(arr2);
//
//    }
        static void Printarray ( int[][] arr3){
            for (int i = 0; i < arr3.length; i++) {
                for (int j = 0; j < arr3[i].length; j++) {
                    System.out.println(arr3[i][j]);
                }

            }
        }
        public static void main (String[]args){
            Scanner sc = new Scanner(System.in);

            int[][] arr = {
                    {1, 2, 3},
                    {12, 32, 13},
                    {90, 67, 66}
            };
//        int r=sc.nextInt();
//        int c= sc.nextInt();
            int arr1[][] = new int[3][4];    // jr smja c cha kahich input nahi dela tri chalel
            // karan r hi deilach lagti lenghth kalayla pn c cha asa pn kahi fix nasta
            // jr value dili tr tevdich c chi value deila lagel
            arr1[0][0] = 12;
            arr1[0][1] = 1;
            arr1[0][2] = 2;

            arr1[1][0] = 9;
            arr1[1][2] = 10;
            arr1[1][1] = 11;

            arr1[2][1] = 12;

//        for(int i=0;i< arr1.length;i++){
//            for(int j=0;j< arr1.length;j++){
//                System.out.println(arr1[i][j]);
//            }
//        }
//        System.out.println(arr1.length);
//        System.out.println(arr.length);
//        Printarray(arr1);

//        for(int i=0;i<r;i++){
//            for(int j=0;j<c;j++){
//                arr1[i][j]= sc.nextInt();
//            }
//        }
//        System.out.println("the array is");
//        System.out.println(2);
//        Printarray(arr1);
//        add(arr,arr1);
            multiply(arr,arr1);


        }
    }

