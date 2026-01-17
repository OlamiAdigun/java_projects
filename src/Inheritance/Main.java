package Inheritance;

public class Main {
    public static void main(String[] args){
        //Always remember that a Child inherit from parent,
        //                       Parent inherit from Grand parent
        System.out.println("Main Method Starts First");
        Dog dog=new Dog("Malu","Eranko");
        Cat cat=new Cat("Ologbo","Eranko ke ji");

        dog.sound();
        cat.sound();
        System.out.println(dog.isAlive);
        System.out.println(cat.lives);
        dog.speak();
        cat.speak();

    }
}
