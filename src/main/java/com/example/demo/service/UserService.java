package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user){
        //logic metier

        //1. vérifier unicité email
        if(userRepository.findByEmail(user.getEmail()) != null){
            throw new RuntimeException("Email already used");
        }

        //2. vérifier qu'il a au moins 18 ans
        if(user.getBirthday() != null
            && user.getBirthday().isAfter(LocalDate.now().minusYears(18))){
            throw new RuntimeException("user is under 18");
        }
        //3. nettoyer numero de tel
        if(user.getPhoneNumber() != null){
            user.setPhoneNumber(user.getPhoneNumber().replaceAll("[\\s-]",""));
        }

        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
    }

    public Optional<User> updateUser(Long id, User updatedUser){
        return userRepository.findById(id).map(user -> {
            user.setName(updatedUser.getName());
            user.setBirthday(updatedUser.getBirthday());
            user.setPhoneNumber(updatedUser.getPhoneNumber());
            user.setEmail(updatedUser.getEmail());

            return userRepository.save(user);
        });
    }

    public void deleteAllUsers(){
        userRepository.deleteAll();
    }

    public void deleteById(Long id){
        userRepository.deleteById(id);
    }
}
