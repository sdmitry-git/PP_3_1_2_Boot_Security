package ru.kata.spring.boot_security.demo.services;

import ru.kata.spring.boot_security.demo.model.Role;

import java.util.List;

public interface RoleService {
    List<Role> findAll();
    List<Role> findAllById(List<Long> ids);
    Role findByName(String name);
    Role save(Role role);
}
