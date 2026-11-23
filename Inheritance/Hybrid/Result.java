package Inheritance.Hybrid;

class Result extends Student implements Sports {
    
    public void play() {
        System.out.println("Student play Cricket.");
    }

    void showResult(){
        System.out.println("Student Passed the exam.");
    }
}
