package bookbuzz.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The application class for springboot
 */
@SpringBootApplication(scanBasePackages = {"bookbuzz.ui", "bookbuzz.springboot"})
public class BookbuzzApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookbuzzApplication.class, args);
    }
    
}
