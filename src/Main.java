import com.iuri.desafio.domain.Bootcamp;
import com.iuri.desafio.domain.Course;
import com.iuri.desafio.domain.Developer;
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

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setName("Bootcamp de Java Profissional");
        bootcamp.setDescription("Bootcamp de Java 24 a nível profissional");
        bootcamp.getContents().add(course);
        bootcamp.getContents().add(course1);
        bootcamp.getContents().add(mentorship);

        Developer developer1 = new Developer();
        developer1.setName("Maria");

        Developer developer2 = new Developer();
        developer2.setName("João");

        developer1.enrollOnBootcamp(bootcamp);
        developer1.advance();
        developer1.advance();
        developer1.advance();

        developer2.enrollOnBootcamp(bootcamp);
        developer2.advance();

        System.out.println(developer1);
        System.out.println(developer2);

//        System.out.println(course);
//        System.out.println(course1);
//        System.out.println(mentorship);

    }
}
