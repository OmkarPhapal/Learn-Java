package Polymorphism.CompileTime;

public class Main {
    public static void main(String[] args) {
        
        Calculator cal = new Calculator();
        
        System.out.println(cal.add(10, 20));
        System.out.println(cal.add(10, 20, 30));
        System.out.println(cal.add(5.5, 3.5));
    }
}
