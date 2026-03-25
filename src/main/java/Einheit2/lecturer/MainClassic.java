package Einheit2.lecturer;

public class MainClassic {

    static void main() {
        Lecturer first = Lecturer.builder().id(1).email("hakbdf").name("Milan").build();

        Lecturer second = Lecturer.builder().id(2).name("Deniz").build();

        System.out.println(first);
        System.out.println(second);

    }
}
