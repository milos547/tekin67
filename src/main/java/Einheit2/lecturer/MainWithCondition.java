package Einheit2.lecturer;

public class MainWithCondition {

    static void main() {
        //Lecturer l = Lecturer.builder().build();// With this I Have to provide everything

        //var Variable = Variable | it will become anything that is written on the right side
        var temp = Lecturer.builder().id(1).email("hakbdf").name("Milan"); // mandatory fields

        String email = "hakbdf";

        if (email != null || email.isEmpty()) temp.email("asdf");

        Lecturer l = temp.build();
        System.out.println(l);
        // With this methode we can add and check other attributes

    }
}
