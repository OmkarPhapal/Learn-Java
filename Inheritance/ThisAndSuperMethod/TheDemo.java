package Inheritance.ThisAndSuperMethod;

class A { //extends Object class by default
    
    A() {
        //super(); is present here by default 
        System.out.println("in A");
    }

    A(int n) {
        //super(); is present here by default 
        System.out.println("in A int");
    }
}

class B extends A {

    B() {
        super();
        System.out.println("in B");
    }

    B(int n) {
        this();
        System.out.println("in B int");
    }
}


public class TheDemo {
    public static void main(String[] args) {
        
        B obj = new B(5);
    }
}
