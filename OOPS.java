public class OOPS {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.name="ishaan";
        s1.roll=456;
        s1.password="1234";

        Student s2=new Student(s1);
        s2.password="xyz";

    }
}

class Pen{
    private String color;
     private int tip;

    String getcolor(){
        return this.color;
    }

    int gettip(){
        return this.tip;
    }

    void setcolor( String newcolor){
        color=newcolor;
    }

    void settip(int newtip){
        tip=newtip;
    }
}

class Student{
    String name;
    int roll;
    String password;

    // shallow copy constructor
    Student(Student s1){
        this.name=s1.name;
        this.roll=s1.roll;
    }

    
    

    Student(){
        System.out.println("Constructor is called...");
    }
    Student(String name){
        this.name=name;
    }
    Student(int roll){
        this.roll=roll;
    }
}
