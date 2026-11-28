package ThisAndSuper;

class Parent {

    void show() {
        System.out.println("Parent Method");
    }
}

class Child extends Parent{

    void show() {
        System.out.println("Child Method");
    }

    void display() {
        show();
        super.show();
    }
}

public class AccessMethods {
    public static void main(String[] args) {
        
        Child obj = new Child();
        obj.display();
    }
}
