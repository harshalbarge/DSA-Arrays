import java.util.Scanner;
public class array2dprblm {

    static int[][] pascal(int n) {
    int [][] ans=new int[n][];
    for(int i=0;i< ans.length;i++){
        // ith row has i+1 columns
        ans[i]=new int[i+1];
        ans[i][0]=ans[i][i]=1;
        for(int j=1;j<i;j++){// vishy kay ahe apn taklay ki 0 column ani i th column la pratyek row chya 1 taka so..
        ans[i][j]=ans[i-1][j]+ans[i-1][j-1];

        }
    }
    return ans;

    }


    static void rotate(int[][] arr,int n){
        inplacetranspose(arr,n,n);
        for(int i=0;i<n;i++){
            reversearr(arr[i]);
        }
       printarray(arr);
    }

static void reversearr(int[] arr){
    int i=0;
    int n=arr.length-1;
    int j=n;
    while(i<j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        i++;
        j--;
    }
    System.out.println(arr);
    }




    static void inplacetranspose(int[][] arr ,int r,int c){   // only applicable for square matrix
        for(int i=0;i<c;i++){
            for(int j=i;j<r;j++){   // j=i chalvaycha karan double swap hota jr o pasun kela tr
               int temp= arr[i][j];      // tr ekdach swap hava mahanun j=1 initialize kela
               arr[i][j]=arr[j][i];
               arr[j][i]=temp;
            }
        }

    }
    static void printarray(int[][] arr){
        for(int i=0;i< arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // find transpose of a matrix

//        int[][]arr=new int[3][3];
        Scanner sc=new Scanner(System.in);
//        for(int i=0;i< arr.length;i++){
//            for(int j=0;j<3;j++){
//                arr[i][j]=sc.nextInt();
//
//            }
//        }
//
//        int[][] arr1=new int[arr.length][arr[0].length];
//        for(int i=0;i< arr1.length;i++){
//            for(int j=0;j<arr[i].length;j++){
//                if(i==j){
//                    int val=arr[i][j];
//                    arr1[i][j]=val;
//
//                    arr[i][j]=arr1[i][j];
//                } else {
//                    int value=arr[i][j];
//                    arr1[j][i]=value;
//
//                }
//            }
//        }
//
//
//        System.out.println("transpose is");
//        printarray(arr1);



        // another method inplace

//inplacetranspose(arr,3,3);
//        printarray(arr);




        //      given square matrix rotate clockwise 90 degree without extra space asa question ahe


//
//int arr1[][]=new int[3][3];
//for(int i=0;i<arr1.length;i++){
//    for(int j=0;j<arr1[i].length;j++){
//        arr1[i][j]=sc.nextInt();
//
//    }
//}
//rotate(arr1,3);

// pascal triangle


        System.out.println("enter the nunmber of rows");
        int n=sc.nextInt();

        int[][] ans=pascal(n);
        printarray(ans);





    }
}
