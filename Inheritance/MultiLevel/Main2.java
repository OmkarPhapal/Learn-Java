package Inheritance.MultiLevel;

public class Main2 {
    public static void main(String[] args) {
        
        VeryAdvCalc obj = new VeryAdvCalc();
        System.out.println("Addition: " + obj.add(10, 15));
        System.out.println("Subtraction: " + obj.sub(20, 15));
        System.out.println("Multiplication: " + obj.multi(2, 15));
        System.out.println("Division: " + obj.div(20, 5));
        System.out.println("Power: " + obj.power(4, 3));
    }
}
