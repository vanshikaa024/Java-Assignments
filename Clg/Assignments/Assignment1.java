import java.util.Scanner;

// Problem Statement
// Write a Java program that accepts an integer N and prints all numbers from 1 to N. For each
// number, print whether it is Even or Odd.
// Input Format
// A single integer N.
// Output Format
// Print each number followed by Even or Odd


// public class Assignment1 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter N: ");
//         int N = sc.nextInt();
//         int i = 1;
//         while(i<=N){
//             System.out.print(i);
//             System.out.print(" -> ");
//             if(i%2==0){
//                 System.out.println("Even");
//             }
//             else{
//                 System.out.println("Odd");
//             }
//             i++;
//         }
//         sc.close();
//     }
// }



// Problem Statement
// Write a Java program that takes an integer N and prints multiplication tables from 1 to N. Each table
// should be printed up to 10.
// Input Format
// A single integer N.
// Output Format
// Print the multiplication table for every number from 1 to N


// public class Assignment1{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter N: ");
//         int N = sc.nextInt();
//         int i = 1;
//         while(i<=N){
//             for(int j = 1;j<=10;j++){
//                 System.out.println(i+" * "+j+" = "+(i * j) );
//             }
//             i++;
//             System.out.println();
//         }
//         sc.close();
//     }
// }



// Problem Statement
// Accept Start and End as input and print all prime numbers in the given range (inclusive).
// Input Format
// First line: Start
// Second line: End
// Output Format
// Print each prime number on a new line


// public class Assignment1{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter Start: ");
//         int start = sc.nextInt();
//         System.out.print("Enter End: ");
//         int end = sc.nextInt();

//         for(int i = start;i<=end;i++){
            
//             boolean isPrime = true;

//             if (i <= 1) {
//                 isPrime = false;
//             } else {
//                 for (int j = 2; j * j <= i; j++) {
//                     if (i % j == 0) {
//                         isPrime = false;
//                         break;
//                     }
//                 }
//             }

//             if (isPrime) {
//                 System.out.println(i);
//             }
//         }
//         sc.close();
//     }
// }



// Problem Statement
// The secret number is 27. The user has 5 attempts to guess it. Print Too Low, Too High, or
// Congratulations accordingly. If not guessed within five attempts, print Better Luck Next Time!
// Input Format
// Five integers representing guesses.
// Output Format
// Print the appropriate response after every guess


public class Assignment1{
    public static void main(String[] args) {
        int secretNo = 27;
            
    }
}