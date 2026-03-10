package org.example;

public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;

    }

    public String processUser() {
        return userRepository.saveUser();
    }
}