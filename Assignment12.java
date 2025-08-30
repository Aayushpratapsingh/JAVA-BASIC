
// write a program to demonstrate 
 class parent {
    int x = 100;

    parent() {
        System.out.println("Parent Constructor");
    }

    void otherMethod() {
        System.out.println("Parent Method");
    }

    void secondMethod() {
        System.out.println("Parent Second Method");
    }
}

class child extends parent {
    int x = 200;

    child() {
        System.out.println("child class contructor");

    }

    void display() {
        super.otherMethod();
        System.out.println("parent class number: " + super.x);
        System.out.println("child clas class number: " + this.x);

    }
}

public class Assignment12 {

    public static void main(String[] args) {
        child child = new child();
        child.display();

    }
}
