import java.util.Arrays;
import java.util.Scanner;
public class input {
    static void printarray(int[] arr){
        for(int i=0;i< arr.length;i++){
            System.out.println(arr[i]);
        }

    }
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
//        System.out.println("enter the size of array");
//        int n=sc.nextInt();
        int[] arr=new int[4];


            arr[1]=3;
            arr[2]=33;
            arr[0]=12;
            arr[3]=98;


//        System.out.println(arr[2]);

//        trying to copy
        int[] arr2=arr;   //we can use function clone to avoid the changes happening in main array
        printarray(arr2);
        System.out.println("chnaging the values of arr2");
        arr2[0]=0;
        arr2[1]=1;
        System.out.println("changed arr is");
        printarray(arr2);

        System.out.println("arry 1 printimg");
        printarray(arr);

//        by using the clone
        int [] arr3=arr.clone();
        arr3[0]=99;
        arr3[1]=100;
        System.out.println("//////////////////////////////");
        printarray(arr);
        System.out.println("///////////////////////////");
        printarray(arr2);
        System.out.println("////////////////////////////");
        printarray(arr3);
        System.out.println();
        int[] arr1= Arrays.copyOf(arr,3);
        arr1[1]=1001;
        printarray(arr1);
        System.out.println();
        System.out.println(arr[1]);
    }
}
