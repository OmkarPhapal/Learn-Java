public class Literals {
    public static void main(String[] args) {
        
        //Literals

        int num = 0b101;    //Binary
        System.out.println(num);    //5

        int num1 = 0x7E;    //Hexa decimal
        System.out.println(num1);   //126

        int num2 = 10_00_000;   //we can put underscore in between numbers
        System.out.println(num2);   //1000000

        double num3 = 12e10;
        System.out.println(num3);

        
        char ch = 'a';
        ch++;
        System.out.println(ch);     //b

    }
}
