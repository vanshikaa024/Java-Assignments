abstract class Person {
    String name;
    int age;
    String phone;
    String aadharNo;

    Person(String name,int age){
        this.age = age;
        this.name = name;
    }
    Person(){
        super();
    }
    Person(String name,int age,String phone,String aadharNo){
        this(name,age);
        this.phone = phone;
        this.aadharNo = aadharNo;
    }
    abstract void func();
    public static void main(String[] args) {

    }
}


// this ==> to call same class constructor
// Super ==> to call Parent class constructor

// Object class becomes the parent of all the classes that has not extended any class

