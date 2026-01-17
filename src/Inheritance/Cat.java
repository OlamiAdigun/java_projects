package Inheritance;

class Cat extends Animal {
    int lives = 2;
    Cat(String name, String kingdom) {
        super(name, kingdom);//super refers to the parent class,
                             // used in constructors and method  overloading
                             // calls the parent constructor to initialize attribute
    }
    @Override
    void sound(){
        System.out.println("This is a cat and this overrides the parent method with the same signature/method name");
    }
    void speak(){
        System.out.println("The cat goes meaoooo");
    }

}
