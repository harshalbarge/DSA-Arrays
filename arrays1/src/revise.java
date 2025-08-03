public class revise {
    public static void main(String[] args) {
//        int[] ages = {1, 2, 3, 4};
//        System.out.println(ages[3]);
//        int[][] rollno = {{1, 2}, {34, 56}, {23, 32}};
//        for (int i = 0; i < rollno.length; i++) {
//            for (int j = 0; j < rollno[i].length; j++) {
//                System.out.println(rollno[i][j]);
//
//            }
//        }
//        System.out.println("//////////////////////////////");
//        System.out.println(rollno.length);

//        calculate sum of all elements
//        int [] arr={1,3,54,65,23};
//        int sum=0;
//        for(int i=0;i< arr.length;i++){
//            sum=sum+arr[i];
//
//        }
//        System.out.println(sum);

//        find maximum value of all the element
//        int arr[]={1,23,46,362434,3526354,36546,25646264,297363};
//        int max=0;
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]>max){
//                max=arr[i];
//            }
//        }
//        System.out.println(max);
//search for element in arr if not return -1

        int arr[] = {1, 2, 3, 4, 5, 321, 32, 4};
        int x = 6;
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                found = true;
                System.out.println(i);
                break;

            }
        }
            if (found==false) {
                System.out.println("-1");
            }

        }
    }

