import com.iuri.desafio.domain.Course;
import com.iuri.desafio.domain.Mentorship;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Course course = new Course();
        course.setTitle("Curso de Java");
        course.setDescription("Curso de Java 24");
        course.setWorkLoad(20);

        Course course1 = new Course();
        course1.setTitle("Curso de Python");
        course1.setDescription("Curso de Python 3");
        course1.setWorkLoad(10);

        Mentorship mentorship = new Mentorship();
        mentorship.setTitle("Mentoria de Javascript");
        mentorship.setDescription("Mentoria de Javascript");
        mentorship.setDate(LocalDate.now());

        System.out.println(course);
        System.out.println(course1);
        System.out.println(mentorship);

    }
}
