import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Student {

    private String name;
    private int age;
    private int semester;
    private String email;
    private String university;

    public Student(String name, int age, int semester, String email, String university) {
        this.name = name;
        this.age = age;
        this.semester = semester;
        this.email = email;
        this.university = university;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getSemester() {
        return semester;
    }

    public String getEmail() {
        return email;
    }

    public String getUniversity() {
        return university;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setUniversity(String university) {
        this.university = university;
    }
}

class Message {

    private String message;

    public Message(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student(
                "Juan Patiño",
                20,
                5,
                "juan.patino@mail.escuelaing.edu.co",
                "Escuela Colombiana de Ingenieria Julio Garavito"
        );

        Student student2 = new Student(
                "Sofia Garcia",
                21,
                5,
                "gina.garcia-z@mail.escuelaing.edu.co",
                "Escuela Colombiana de Ingenieria Julio Garavito"
        );

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);

        List<String> studentInfo = students.stream()
                .map(s ->
                        s.getName() + ", estudiante de "
                        + s.getSemester() + "° semestre, "
                        + s.getAge() + " años"
                )
                .collect(Collectors.toList());

        List<String> emails = students.stream()
                .map(Student::getEmail)
                .collect(Collectors.toList());

        String messageText =
                "¡Hola, bienvenidos! Nosotros somos la pareja conformada por "
                + studentInfo.get(0) + " y " + studentInfo.get(1)
                + ". Nuestros correos institucionales son "
                + emails.get(0) + " y " + emails.get(1) + ".";

        Message message = new Message(messageText);

        System.out.println(message.getMessage());
    }
}
