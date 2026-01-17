package objects;

public class Main {
    public static void main(String[] args){
        //Object = An entity that holds data (attributes) and perform actions(method)
        System.out.println("This is object");
        Car car=new Car();
        System.out.println(car.color);
        System.out.println(car.make);
        System.out.println(car.year);
        System.out.println(!car.isRunning);

        System.out.println();

        System.out.println(car.isRunning);
        car.start();
        System.out.println(car.isRunning);
        car.stop();
        System.out.println(car.isRunning);
        car.drive();


    }
}
