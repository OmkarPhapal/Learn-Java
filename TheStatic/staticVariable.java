class Mobile 
{
    String brand;
    int price;
    String name;

    void show(){
        System.out.println(brand + " : " + price + " : " + name);
    }
}

public class staticVariable {
    public static void main(String[] args) {

        Mobile m1 = new Mobile();
        m1.brand = "Apple";
        m1.price = 150000;
        m1.name = "Smartphone";

        m1.show();

    }
}
