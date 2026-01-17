package constructors_overload;

public class Student {
    String name;
    String department;
    int age;
    static int studentCount=0;

    Student(String name){
        this(name,"Not Provided",0);
    }
    Student(String name,String department){
        this(name,department,0);
    }
    Student(String name,String department,int age){
        this.name=name;
        this.department=department;
        this.age=age;
        studentCount++;
    }

}
