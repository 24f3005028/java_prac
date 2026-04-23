// javac SingleInheritance.java
// java SingleInheritance
public class SingleInheritance {
    public static void main(String[] args) {
        Person pers = new Person("parveen", 38);
        pers.display();


        Student stu = new Student("stu", 13, 1988);
        stu.displayStu();
    }
}

class Person {
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println("name is " + name + " Age is " + age );
    }

}

class Student extends Person {
    int rollNo;
    Student(String name, int age, int rollNo){
        super(name, age);
        this.rollNo = rollNo;
    }
    void displayStu(){
        display();
        System.out.println("roll no " + rollNo );
    }
}


