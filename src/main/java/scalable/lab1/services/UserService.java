package scalable.lab1.services;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import scalable.lab1.models.User;
import scalable.lab1.repositories.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUser(){
        return userRepository.findAll();
    }

    public Optional<User> getUserById(String id) throws ResponseStatusException {
        return userRepository.findById(id);
    }

    public User createUser(User user){
        return userRepository.save(user);
    }


}
