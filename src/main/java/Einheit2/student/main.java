package Einheit2.student;

public class main {
    public static void main(String[] args) {


        Student s0 = new Student(); //no Args
        Student s1 = new Student("Deniz", "Kuskan", "hgajdsbkh"); // Required Args
        Student s2 = new Student(1,"ahds", "huahad", "jadfsk", "hfsdhsd",  true); // all args



        System.out.println(s0);
        System.out.println(s1);
        System.out.println(s2);

    }
}
