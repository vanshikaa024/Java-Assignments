public class Arrays {
    public static void main(String[] args) {

        // int[] arr = {1,2,3,4,5};

        // Traversal

        // for(int ele : arr){
        //     System.out.println(ele);
        // }

        // for(int i = 0; i<=arr.length-1; i++){
        //     System.out.println(arr[i]);
        // }

        // Reverse

    //     int[] brr = new int[arr.length];
    //     int i = arr.length-1;
    //     int j = 0;
    //     while(i>=0){
    //         brr[i] = arr[j];
    //         j++;
    //         i--;
    //     }
    //     for(int k = 0;k<=arr.length-1;k++){
    //         System.out.println(brr[k]);
    //     }
    // }



        // Max and Min

    //     int max = arr[0];
    //     for(int i =0; i<= arr.length-1;i++){
    //         if(arr[i]>max){
    //             max = arr[i];
    //         }
    //     }
    //     System.out.println(max);
    // }



    //     int min = arr[0];
    //     for(int i = 0;i<=arr.length-1;i++){
//         if(arr[i]<min){
//             min = arr[i];
//         }
//     }
//     System.out.println(min);
// }
// }


    //     int max = Integer.MIN_VALUE;
    //     for(int i = 0;i<arr.length;i++){
    //         if(arr[i]>max){
    //             max = arr[i];
    //         }
    //     }
    //     System.out.println(max);
    // }


    // Leader in an array

    //     int[] arr = {17,4,6,9,2};
    //     for(int i = 0;i<arr.length;i++){
    //         boolean isLeader = true;
    //         for(int j = i+1;j<arr.length;j++){
    //             if(arr[i]<arr[j]){
    //                 isLeader= false;
    //                 break;
    //             }
    //         }
    //         if(isLeader == true){
    //             System.out.println(arr[i]);
    //         }
    //     }
    // }



    


    // BY single pass

        int[] arr = {17, 4, 6, 9, 2};

        int maxFromRight = arr[arr.length - 1];

        System.out.print(maxFromRight + " ");

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] >= maxFromRight) {
                maxFromRight = arr[i];
                System.out.print(maxFromRight + " ");
            }
        }
    }
}