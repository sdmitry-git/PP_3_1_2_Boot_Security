package ru.kata.spring.boot_security.demo.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.kata.spring.boot_security.demo.dao.UserRepository;
import ru.kata.spring.boot_security.demo.model.User;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public List<User> index() {
        return userRepository.findAllWithRoles();
    }

    @Override
    public User show(int id) {
        return userRepository.findByIdWithRoles((long) id);
    }

    @Override
    @Transactional
    public void save(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void update(int id, User updateUser) {
        User userUpdate = show(id);
        userUpdate.setName(updateUser.getName());
        userUpdate.setLastName(updateUser.getLastName());
        userUpdate.setAge(updateUser.getAge());
        userUpdate.setUsername(updateUser.getUsername());

        userUpdate.setRoles(updateUser.getRoles());

        if(updateUser.getPassword() != null && !updateUser.getPassword().isEmpty()) {
            userUpdate.setPassword(passwordEncoder.encode(updateUser.getPassword()));
        }
        userRepository.save(userUpdate);
    }

    @Override
    @Transactional
    public void delete(int id) {
        userRepository.deleteById((long) id);
    }
}
