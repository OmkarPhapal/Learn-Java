package ClassAndObject;
// Create class 
class Calculator{

    public int add(int n1, int n2){
        int r = n1 + n2;
        return r;
    }

    public int sub(int n1, int n2){
        int r = n1 - n2;
        return r;
    }
}



public class Demo {
    public static void main(String[] args) {

        int num1 = 7;
        int num2 = 3;

        // Create Object
        Calculator cal = new Calculator();

        int a = cal.add(num1, num2);
        System.out.println(a);

        int s = cal.sub(num1, num2);
        System.out.println(s);
    }
}
