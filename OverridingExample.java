// overriding method 
// if parent class lai child class ma call garne
// if child class ma change gara vana then print huda child class ma ja change garako tai print hunxa
// child class name ko object garaune
 
// The method name, return type, and parameters must be the same as in the
    // parent class.









    
// Parent Class
class Animal {
    void sound() {
        System.out.println("Animals make sounds");
    }
    void sound1() {
        System.out.println("Animals make sounds");
    }
    void sound2() {
        System.out.println("Animals make sounds");
    }
}

// Child Class
class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
    void sound1() {
        System.out.println("Dog barks");
    }
}

public class OverridingExample {
    public static void main(String[] args) {
        Dog a = new Dog();  
        a.sound(); 
        a.sound1();
        a.sound2();
        System.out.println("------------------------------------------------");

     

    }
}
