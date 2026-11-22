public class Human {

    private int age;
    private String name;

    // Non-Parameterized
    public Human() {
        age = 20;
        name = "Omkar";
    }

    // Parameterized 
    public Human(int age, String name){
        this.age = age;
        this.name = name;
    }

    public static void main(String[] args) {
        Human obj1 = new Human();
        Human obj2 = new Human(22, "Ram");

        System.out.println(obj1.name +" "+ obj1.age);
        System.out.println(obj2.name +" "+ obj2.age);
    }
}
