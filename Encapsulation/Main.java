package Encapsulation;

public class Main {
        public static void main(String[] args) {
            Human obj = new Human();
             obj.setAge(20);
             obj.setName("Omkar");

            System.out.println(obj.getName() + " : " + obj.getAge());
        }
}