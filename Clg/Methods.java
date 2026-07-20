// public class Methods{

//     static void generateOTP(){
//         double num = Math.random() * 10000 ;
//         int OTP = (int)num % 10000;
//         System.out.println("OTP: "+ OTP);
//     }
//     public static void main(String[] args){
//         generateOTP();
//     }
// }\


// public class Methods{

//     static void generateOTP(){
//         double num = Math.random() * 10000 ;
//         int OTP = (int)num;
//         while(OTP < 1000){
//             OTP = OTP * 10;
//         }
//        return OTP;
//     }

//     static void emailVerification(int genOTP){
//         System.out.println(genOTP);
//     }
//     public static void main(String[] args){
//         int OTP = generateOTP();
//         emailVerification(OTP);
//     }
// }




// Call stack  (Last in fisrt out)


// public class Methods{
//     static void table(int n){
//         if(n<=10){
//         System.out.println("7*"+n+"="+(7*n));
//         table(n+1);
//         }
//     }
//     static void main(String[] args){
//         table(1);
//     }
// } 


public class Methods{
    static String CollegeName = "abc";
    String name = "hi";

    void getInfo(){
    System.out.println(name);
    System.out.println(CollegeName);
    }

    void newInfo(){
        getInfo();
    }
    public static void main(String[] args) {
        System.out.println(CollegeName);
        Methods st = new Methods();
        st.getInfo();
    }
}