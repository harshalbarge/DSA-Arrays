public class twopointer {
    static void Printarray(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        // sort an array of 0s and 1s
        // simple sorting karun takli

        int arr[] = {4,3,2,1};
        int n = arr.length;
//        for(int  i=0;i<arr1.length;i++){
//            for(int j=i+1;j< arr1.length;j++){
//                if(arr1[j]<arr1[i]){
//                    int temp=arr1[i];
//                    arr1[i]=arr1[j];
//                    arr1[j]=temp;
//                }
//            }
//        }
//
//
//
//        Printarray(arr1);
           //  atta zeores and 1s sort with two pointer approach
           // yaat ekach traversal madhe solve zala
        int left = 0;
        int right = n - 1;
//        while (right > left) {
//            if (arr[left]==1 && arr[right]==0) {
//                int temp = arr[left];
//                arr[left] = arr[right];
//                arr[right] = temp;
//                left++;
//                right--;
//            }
//            if(arr[left]==0){
//                left++;
//            }
//            if(arr[right]==1){
//                right--;
//
//            }
//        }
//            Printarray(arr);




        // given array madhe elents ahet even and odd so output madhe even aadhi ale pahijet ani nantr odd

//             while(left<right){
//                 if(arr[left]%2==1 && arr[right]%2==0){
//                     swap(arr,left,right);
//                     left++;
//                     right--;
//
//                 }
//                 if(arr[left]%2==0){
//                     left++;
//
//                 }
//                 if(arr[right]%2==1){
//                     right--;
//                 }
//             }
//             Printarray(arr);


        // given array is of any integer with ascending order you have give output an array with ascending order of thier respective

        int[] res=new int[n];
        int j=0;
        while(left<=right){
            if(Math.abs(arr[left])>Math.abs(arr[right])){
                res[j++]=arr[left]*arr[left];
                left++;


            }
            else{
                res[j++]=arr[right]*arr[right];
                right--;
            }

        }

Printarray(res);
        System.out.println();
        for(int i= res.length-1;i>=0;i--){
            System.out.println(res[i]);
        }
    }
}
