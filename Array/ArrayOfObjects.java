class Student {
    int rollNo;
    String name;
    int marks;
}

public class ArrayOfObjects {
    public static void main(String[] args){

        Student s1 = new Student();
        s1.rollNo = 10;
        s1.name = "Omkar";
        s1.marks = 90;

        Student s2 = new Student();
        s2.rollNo = 20;
        s2.name = "Harsh";
        s2.marks = 80;

        Student s3 = new Student();
        s3.rollNo = 30;
        s3.name = "Sushant";
        s3.marks = 88;

        Student Students[] = new Student[3];
        Students[0] = s1;
        Students[1] = s2;
        Students[2] = s3;

        // System.out.println(Students);
        // for (int i = 0; i < Students.length; i++){
        //     System.out.println(Students[i].name + " : " + Students[i].marks);
        // }

        
        // Enhanced for loop
        for (Student stud : Students){
            System.out.println(stud.name + ": " + stud.marks);
        }

    }
}
