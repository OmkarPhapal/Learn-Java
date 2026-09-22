class Calculator{
    
    public int add(int a, int b){
        return a + b;
    }

    public int add(int a, int b, int c){
        return a + b + c;
    }

    public double add(double a, int b){
        return a + b;
    }
}

public class MethodOverloading {
    public static void main(String[] args){

        Calculator cal = new Calculator();

        int r = cal.add(5, 6, 9);
        System.out.println(r);
    }
}
