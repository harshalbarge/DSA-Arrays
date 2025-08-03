import java.util.Arrays;

public class problems {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 21, 33};
//        findout occurance of x
        int x = 5;
//        int last_occurance=0;
        int count = 0;
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]==x){
//                count++;
//                if(i>last_occurance){
//                    last_occurance=i;
//                }
//            }
//        }
//        System.out.println("count is "+count);
//        System.out.println(last_occurance);

//        /which element of array are strictly greater than it
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > x) {
//                count++;
//
//            }
//        }
//        System.out.println(count);

//        check array is sorted or not
//        boolean sorted=true;
//
//        for(int i=1;i< arr.length;i++){
//            if(arr[i]<arr[i-1]){
//                sorted=false;
//                break;
//
//
//            }
//
//        }
//        if(sorted==false){
//            System.out.println("not");
//
//        }
//        else{
//            System.out.println("yes");
//        }

//        get an array which have first number as smallest of given array and second number the largest of array
        int max=arr[0];
        int min=arr[0];
        int arr1[]=new int[2];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];


            }

            if(arr[i]<min){
                min=arr[i];



            }
        }
        arr1[0]=max;
        arr1[1]=min;
        for(int i=0;i< arr1.length;i++){
//            System.out.println(arr1[i]);
        }
        Arrays.sort(arr);  //in built function to sort array package Arrays ahe
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

    }
}

