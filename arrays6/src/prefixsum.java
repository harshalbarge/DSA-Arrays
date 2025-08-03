import java.util.Arrays;
import java.util.Scanner;

public class prefixsum {
    static void Printarray(int[] arr){
        for(int i=0;i< arr.length;i++){
            System.out.println(arr[i]);
        }
    }
    public static int[] prefixsum(int[] arr) {
        int[] pref = new int[arr.length];
        pref[0] = 0;
        for (int i = 1; i < arr.length; i++) {
            pref[i] = pref[i - 1] + arr[i];
        }
        return pref;
    }
    public static void main(String[] args) {
        // given array ch return prefix sum

// atta query dili jail ki l pasun r yaa range madhlya elements ch sum in 1 indexing madhe kadaychay
        // 1 indexing mahanje indexing 0 pasun nahitr 1 pasun
        // atta yala optimize solution kay ahe samaja l=3 and r=5 dilay tr sangitlya ki index  3 pasun index 5 paryant kada sum asa question ahe
        //yaat apn prefix sum of index 5 minus index 2 paryant karaicha
        Scanner sc = new Scanner(System.in);
//        int n=sc.nextInt();
//        int[] a =new int[n+1];
////        int[] pref=new int[a.length];
////        prefixsum(a);  // a becomes: {1, 3, 6, 10, 15}
//
//
//
//
//        for (int i = 1; i <= n; i++) {
//            System.out.println("Enter the " + i + "th element:");
//            a[i] = sc.nextInt();
//        }
//
//        int[] arr = prefixsum(a); // arr is the prefix sum array
//
//        System.out.println("Enter the range values of l and r (1-based index):");
//        int l = sc.nextInt();
//        int r = sc.nextInt();
//
//        int ans = arr[r] - arr[l - 1]; // Use prefix sum array
//
//        System.out.println("Sum from " + l + " to " + r + " is: " + ans);





        // check if we can partition the array into two subarrays with eaual sum.more
        //formally check prefix sum of a part of array is eaual to suffix sum of rest of array

//int arr[]={1,2,3,3,2,1};
//        int totalsum=0;
//int prefixsum=0;
//for(int i=0;i<arr.length;i++){
//    totalsum+=arr[i];
//
//}
//
//for(int i=0;i< arr.length;i++){
//    prefixsum+=arr[i];
//    int suffix=totalsum-prefixsum;
//    if(suffix==prefixsum){
//        System.out.println("true");
//    }
//
//
//}
//







    }


}