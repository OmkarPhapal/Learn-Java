public class TypeCasting {
    public static void main(String[] args) {

        // implicit conversion / type conversion

        byte p = 80;
        int q = p;
        System.out.println(q);


        // Explicit conversion / type casting
        int a = 257;
        byte b = (byte)a;
        System.out.println(b);  //1

        float f = 5.6f;
        int t = (int)f;
        System.out.println(t);


        //type promotions
        byte i = 10;
        byte j = 30;

        int res = i * j;
        System.out.println(res);    //300
    }
}
