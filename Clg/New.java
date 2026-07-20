
    public class New{
        static int d = 45;
        void access(){
            System.out.println(d);
        }
    public static void main(String[] args) {
        New s1 = new New();
        System.out.println(d);
        s1.access();
    }
}


