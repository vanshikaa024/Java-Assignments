// 2-D Sparse array traversal
// Creation of int array 

// public class Array1 {
//       static void helper(int arr[]){
//         int i = 0;
//         int j = arr.length-1;

//         while(i<j){
//             int temp = arr[i];
//             arr[i] = arr[j];
//             arr[j]= temp;
//             i++;
//             j--;
//         }
//         }
            
//     public static void main(String[] args){
//         int arr[] = {1,2,3,4};
//         helper(arr);
//         for(int i = 0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }




// public class Array1 {
//       static void helper(int arr[]){
//         int cz = 0;

//         for(int i = 0;i<arr.length;i++){
//             if(arr[i] == 0){
//                 cz++;
//             }
//         }
//         for(int i = 0;i<arr.length;i++){
//             if(i<cz){
//                 arr[i]=0;
//             }
//             else{
//                 arr[i]=1;
//             }
//         }
//         }
            
//     public static void main(String[] args){
//         int arr[] = {0,1,1,0,0,1};
//         helper(arr);
//         for(int i = 0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }





// public class Array1 {
//       static void helper(int arr[]){
//         int i = 0;
//         int j = arr.length-1;
//         while(i<=j){
//             if(arr[i] == 1){
//                 int temp;
//                 temp = arr[i];
//                 arr[i] = arr[j];
//                 arr[j]= temp;
//             }
//             j--;
//             i++;
//     }       
// }
      
//     public static void main(String[] args){
//         int arr[] = {0,1,1,0,0,1};
//         helper(arr);
//         for(int i = 0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }





// public class Array1 {
//       static void helper(int arr[]){
//         int i = 0;
//         int j = arr.length-1;
//        while(i<arr.length){
//             if(arr[i] % 2== 0){
//                 int temp;
//                 temp = arr[i];
//                 arr[i] = arr[j];
//                 arr[j] = temp;
//             }
//             j--;
//             i++;
//        }
//     }       

      
//     public static void main(String[] args){
//         int arr[] = {11,10,8,3,5,1};
//         helper(arr);
//         for(int i = 0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }





// Sort the array of 0s;1s and 2s  {1,1,2,0,2,1,1,0,2,1}
// public class Array1 {
//       static void helper(int arr[]){
//         int i = 0;
//        }    
      
//     public static void main(String[] args){
//         int arr[] = {11,10,8,3,5,1};
//         helper(arr);
//         for(int i = 0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }

class Test{
    int data;
    public static void main(String[] args) {
        Test t1 = new Test();
        System.out.println(t1.data);
    }
}