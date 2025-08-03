import java.util.Scanner;

public class swapping {
    public static void main(String[] args) {
        // simple swapping between a and b
        int a=9;
        int b=3;
//        int temp=a;
//        a=b;
//        b=temp;
//        System.out.println(a);
//        System.out.println();
//        System.out.println(b);
//
        // swap numbers without using temp variable swap using sum and diffrence method

//    a=(a+b);
//    b=a-b;
//    a=a-b;
//        System.out.println(a);
//        System.out.println();
//        System.out.println(b);


        // reverse an array
        int arr1[]={1,2,3,4,5};
//        int n= arr.length;
//        int j=0;
//        int[] arr2=new int[n];
//        for(int i=n-1;i>=0;i--){
//            arr2[j++]=arr[i];
//        }
//        for(int i=0;i<arr2.length;i++){
//            System.out.println(arr2[i]);
//        }

        // another method
//        int n = arr.length;
//        for (int i = 0; i < n / 2; i++) {
//            int temp = arr[i];
//            arr[i] = arr[n - 1 - i];
//            arr[n - 1 - i] = temp;
//        }
//        for(int i=0;i<arr.length;i++){
//            System.out.println(arr[i]);
//        }


        // rotate the array

//        int n=arr.length;
//        Scanner sc=new Scanner(System.in);
//        int k=sc.nextInt();
//
//         k=k%n;
//         int[] arr1=new int[n];
//         int j=0;
//         for(int i=n-k;i<n;i++){
//             arr1[j++]=arr[i];
//
//
//         }
//         for(int i=0;i<n-k;i++){
//             arr1[j++]=arr[i];
//         }
//         for(int i=0;i< arr1.length;i++){
//             System.out.println(arr1[i]);
//         }


         //another method without using another array
int n= arr1.length;
Scanner sc= new  Scanner(System.in);
int i=0;
int j=n-1;
int k=sc.nextInt();
k=k%n;
while(i<j){
    int temp=arr1[i];
    arr1[i]=arr1[j-k];
    arr1[j-k]=temp;
    i++;
    j--;

}
while(i<j){
    int temp=arr1[i];
    arr1[i-k]=arr1[j];
    arr1[j]=temp;
    i++;
    j--;

}
while(i<j){
    int temp=arr1[i];
    arr1[i]=arr1[j];
    arr1[j]=temp;
    i++;
    j--;

}
for(int h=0;h< arr1.length;h++){
    System.out.println(arr1[h]);

}




    }
}
