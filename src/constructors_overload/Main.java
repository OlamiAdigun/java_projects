package constructors_overload;

public class Main {
    public static void main(String[] args){
      Student student1=new Student("Olorogun Lukman");
      Student student2=new Student("Ajenifuja Salimonu","Insurance");
      Student student3=new Student("Amulumola Hafusat","Insurance",17);
        System.out.println("Demonstrating Constructor Overload");

        System.out.println("/*------------Constructor With One Parameter-----------*/");
        System.out.println(student1.name);
        System.out.println(student1.department);
        System.out.println(student1.age);
        System.out.println();

        System.out.println("/*------------Constructor With Two Parameters-----------*/");
        System.out.println(student2.name);
        System.out.println(student2.department);
        System.out.println(student2.age);
        System.out.println();

        System.out.println("/*------------Constructor With Three Parameters-----------*/");
        System.out.println(student3.name);
        System.out.println(student3.department);
        System.out.println(student3.age);

        System.out.println(Student.studentCount);
    }

}
