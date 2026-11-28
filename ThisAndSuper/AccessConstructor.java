package ThisAndSuper;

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
    int a = 10;

    B() {
        super();
        System.out.println("in B");
    }

    B(int n) {
        this();
        System.out.println("in B int");
    }
}


public class AccessConstructor {
    public static void main(String[] args) {
        
        B obj = new B(5);
        System.out.println(obj.a);
    }
}
