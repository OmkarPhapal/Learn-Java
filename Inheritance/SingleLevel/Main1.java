package Inheritance.SingleLevel;

public class Main1 {
    public static void main(String[] args) {
        
        AdvCalc obj = new AdvCalc();
        System.out.println("Addition: " + obj.add(10, 15));
        System.out.println("Subtraction: " + obj.sub(20, 15));
        System.out.println("Multiplication: " + obj.multi(2, 15));
        System.out.println("Division: " + obj.div(20, 5));
    }
}
