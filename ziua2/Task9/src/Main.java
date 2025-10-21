import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students= new ArrayList<>();
        students.add(new Student());
        students.add(new Student("Ion",9));
        students.add(new Student("Ana",7));
        students.add(new Student("Vasile"));
        students.add(new Student());
        for (Student student : students) {
            System.out.println(student);
        }
    }
}