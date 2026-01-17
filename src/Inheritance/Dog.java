package Inheritance;

class Dog extends Animal{
    int lives = 9;
    Dog(String name,String kingdom){
        super(name,kingdom);
    }
    @Override
    void sound(){
        System.out.println("This is a dog and this overrides the parent method with the same signature/method name");
    }
    void speak(){
        System.out.println("The cat goes mwoaoof");
    }


}
