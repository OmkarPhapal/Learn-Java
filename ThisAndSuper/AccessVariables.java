package ThisAndSuper;

class Parent {
    int a = 10;
}

class Child extends Parent{
    int a = 20;

    void display() {
        System.out.println(this.a);
        System.out.println(super.a);
    }
}

public class AccessVariables {
    public static void main(String[] args) {

        Child ch = new Child();
        ch.display();
    }
}
