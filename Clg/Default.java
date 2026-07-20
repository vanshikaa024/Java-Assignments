// public class Default {
//     public static void main(String[] args) {
//         char a;
//         System.out.println(a);  
//     }
// }

// numeric => 0, 0.0
// String => null
// char => / u0000


// Static variables belongs to class and can be accessed by Static functions
// Non static variables belongs to objects and can be accessed by both static and non static

// void getInfo(int age);
// Sugnature => getInfo int

// int getSomeInfo(int num,int age);
// getSomeInfo(int,int)

// int getSomething(string name,int age);
// getSomething(string int)

// in making cnstructors, name should be same but the parameter can be differ and order can be changed

// random access => accessing element without using previous elements



class Person{
    String name;
    int age;

    Person(){

    }
    Person(String name){
        this.name = name;
    }
}
public class Default{
    public static void main(String[] args) {
        Person p = new Person();
        Person p2 = new Person("Tina");
    }
}