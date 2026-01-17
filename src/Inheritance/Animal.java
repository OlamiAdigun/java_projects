package Inheritance;

public class Animal {
    String name;
    String kingdom;
    boolean isAlive;

    Animal(String name,String kingdom) {
        this.name=name;
        this.kingdom=kingdom;
        isAlive=true;
    }
    void eat(){
        System.out.println("This is animal is eating");
    }
    void sound(){
        System.out.println("This is method in the parent animal class");
    }
}
