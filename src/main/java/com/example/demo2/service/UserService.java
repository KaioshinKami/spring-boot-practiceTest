package com.example.demo2.service;

import com.example.demo2.repository.User;
import com.example.demo2.repository.UserRepository;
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

    public List<User> findAll(){
        return userRepository.findAll();
    }

    public User create(User user){
        User existUser = userRepository.findByEmail(user.getEmail());
        if (existUser != null) {
            throw new IllegalArgumentException("Пользователь с таким email уже существует");
        }
        user.setAge(Period.between(user.getBirth(), LocalDate.now()).getYears());
        return userRepository.save(user);
    }

    public void delete(Long id){
        Optional<User> optionalUser = userRepository.findById(id);
        if(optionalUser.isEmpty()){
            throw new IllegalArgumentException("Пользователь с таким id не существует");
        }
        userRepository.deleteById(id);
    }

    public void update(Long id, User updatedUser) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            throw new IllegalStateException("Юзера с id: " + id + " не существует");
        }

        User existingUser = optionalUser.get();

        String email = updatedUser.getEmail();
        String name = updatedUser.getName();

        if (email != null && !email.equals(existingUser.getEmail())) {
            User userByEmail = userRepository.findByEmail(email);
            if (userByEmail != null) {
                throw new IllegalStateException("Юзер с таким email уже существует");
            }
            existingUser.setEmail(email);
        }

        if (name != null && !name.equals(existingUser.getName())) {
            existingUser.setName(name);
        }

        userRepository.save(existingUser);
    }



}
