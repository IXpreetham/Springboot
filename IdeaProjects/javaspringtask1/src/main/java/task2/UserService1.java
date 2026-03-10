package task2;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class UserService1 implements InitializingBean, DisposableBean {

    private UserRepository1 userRepository;

    public UserService1(UserRepository1 userRepository) {
        this.userRepository = userRepository;
        System.out.println("UserService1 Constructor");
    }

    @PostConstruct
    public void init() {
        System.out.println("PostConstruct called");
    }

    @Override
    public void afterPropertiesSet() {
        System.out.println("afterPropertiesSet called");
    }

    public void processUser() {
        System.out.println("Processing user...");
        userRepository.saveUser();
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("@PreDestroy called");
    }

    @Override
    public void destroy() {
        System.out.println("destroy called");
    }
}