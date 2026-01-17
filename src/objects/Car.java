package objects;

public class Car {
    String color="Black";
    String make="Volvo";
    int year=2024;
    boolean isRunning=false;
    void start(){
        isRunning=true;
        System.out.println("You start the car engine.");
    }
    void stop(){
        isRunning=false;
        System.out.println("You stopped the car engine");
    }
    void drive(){
        System.out.println("You drive the "+make);
    }
}
