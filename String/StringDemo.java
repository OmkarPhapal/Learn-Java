public class StringDemo {
    public static void main(String[] args) {
        
        // String is a class in java
        String surName = new String(" Phapal");

        String name = "Omkar";
        name = name + " Phapal";
        System.out.println(name);

        String s1 = "Omkar";
        String s2 = "Omkar";

        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));
    }
}