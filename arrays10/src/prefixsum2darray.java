import java.util.Scanner;

public class prefixsum2darray {
    static void prefix(int arr[][],int rowindex){
        for(int j=1;j<arr[rowindex].length;j++){
            arr[rowindex][j]+=arr[rowindex][j-1];
        }

    }

    static void prefixsumarr(int arr[][]){
        int r= arr.length;
        int c=arr[0].length;
        for(int i=0;i<r;i++){
            for(int j=1;j<c;j++){
                arr[i][j]=arr[i][j]+arr[i][j-1];
            }
        }
        for(int j=0;j<c;j++){
            for(int i=1;i<r;i++){
                arr[i][j]=arr[i][j]+arr[i-1][j];
            }
        }

    }
    static  int findsum3(int [][] arr,int l1,int r1,int l2,int r2){
        int ans=0;
        int sum=0,left=0,up=0,upleft=0;
        prefixsumarr(arr);
         sum=arr[l2][r2];
         if(r1>=1) {
             left = arr[l2][r1 - 1];
         }
         if(l1>=1) {
             up = arr[l1 - 1][r2];
         }
         if(l1>=1 && r1>=1) {
             upleft = arr[l1 - 1][r1 - 1];
         }
        ans=(sum-left-up)+upleft;

        return ans;

    }

    static void printarr(int[][] arr) {
        System.out.println("Matrix:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int arr[][]=new int[n][n];
      for(int i=0;i<n;i++){
          for(int j=0;j<n;j++){
              arr[i][j]= sc.nextInt();
          }
      }
      printarr(arr);
//      // used brutforce to print sum
//        System.out.println("enter the the cordinate first");
//        int l= sc.nextInt();
//        System.out.println("enter the second element of first cordinate");
//        int r= sc.nextInt();
//        System.out.println("enter the secomd cordinate first element");
//        int s= sc.nextInt();
//        System.out.println("enter the second cordinate second element");
//        int s1= sc.nextInt();
//        int sum=0;
//        for(int i=l;i<=s;i++){
//            for(int j=r;j<=s1;j++){
//                sum+=arr[i][j];
//            }
//        }
//        System.out.println();
//        System.out.println(sum);
//




              //method 2 - precalculating the horizontal sum of each row in the matrix
//        for(int i=l;i<s;i++){
//            prefix(arr,i);    // l pasun chya row te s paryantchya row chi  prefix sum kadli direct
//        }
//        for (int i = l; i <= s; i++) {
//            if (r == 0)
//                sum += arr[i][s1];
//            else
//                sum += arr[i][s1] - arr[i][r - 1];  // kontya index pasun dusrya index paryant sum pahij asel prefix sum madhe tyacha formula ah
//
//        }
//
//        System.out.println("Sum is: " + sum);

        // jr yaat multiple queries run kelya tr yaat sarvat kami time complexity ahe karan parat traverse karayla lagnar nahi




        // atta kay next method ki apan atta purna row wise prefix sum kadaycha nantr tyatch column wise prefix sum kadaycha
        //mg tyat aplyala kaltay ki konta pn cordinate ghya row ani column cha tyachi ji value asnar ahe
        // tich sum ahe tyacha aat abanat asnarya rectangle chi


        // suppose atta 2 cordinates dilet l1,r1 ani l2,r2 tr atta tuhala yanchya madhla sum kadaychay
        //mg atta tumhi hita ans=sum-up-left+upleft karnar
        //sum=arr[l2][r2]  //up=tya ans chya cordinate chya varti bannara rectangle arr[l1-1][r2]
        //left=arr[l2][r1-1]
        //upleft joh donhit pn common ahe toh don vela substract hou naye mahanun add kelay
//        upleft=arr[l1-1][r1-1]

        System.out.println(findsum3(arr,0,0,2,2));




    }
}
