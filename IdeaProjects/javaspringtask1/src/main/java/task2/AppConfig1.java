package task2;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;

@Configuration
public class AppConfig1 {

    @Bean
    public UserRepository1 userRepository1() {
        return new UserRepository1();
    }

    @Bean
    public UserService1 userService1() {
        return new UserService1(userRepository1());
    }
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig1.class);

        UserService1 service = context.getBean(UserService1.class);
        service.processUser();

        context.close();
    }
}