public class StringDemo {
    public static void main(String[] args) {
        
        // String is a class in java
        
        String name = "Omkar";
        name = name + " Phapal";
        System.out.println(name);
        

        // == vs .equals()
        
        String s1 = "Omkar";
        String s2 = "Omkar";
        
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));
        
        
        //Object of String 
        String surName = new String(" Phapal");
        String surName1 = new String(" Phapal");
        
        // == vs .equals()
        System.out.println(surName == surName1);
        System.out.println(surName.equals(surName1));

    }
}