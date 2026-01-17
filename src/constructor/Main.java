package constructor;

public class Main {
    public static void main(String[] args){
        // Constructor == is a special method to initialize objects
        // You can pass arguments to a constructor and set up initial values

       Student student1=new Student("Nurullahi",34,3.4,true);
       Student student2=new Student("Patrik",23,3.7,true);
       Student student3=new Student("Adiguolami",42,3.7,false);

        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.gpa);
        System.out.println(student1.isEnrolled);
        System.out.println("========================================================");
        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.gpa);
        System.out.println(student2.isEnrolled);
        student1.study();
        student2.study();









    }
}
