public class inherit {
    public static void main(String[] args) {
        Dog d1=new Dog();
        d1.eat();
    }
}

//Base class
class Animal{
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breathes(){
        System.out.println("eats");
    }
}

//Derived class
// class Fish extends  Animal{
//     int fins;

//     void swim(){
//         System.out.println("swims in water");
//     }
// }

// class Dog extends Fish{

// }

class Mammals extends Animal{
    int legs;
}

class Dog extends Mammals{
    String breed;
}