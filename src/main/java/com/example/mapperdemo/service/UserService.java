package com.example.mapperdemo.service;


import com.example.mapperdemo.model.UserDTO;
import com.example.mapperdemo.model.UserEntity;
import com.example.mapperdemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserService {
    private final UserRepository repository;
    private final DataFormatter formatter;

    @Autowired
    public UserService(UserRepository repository, @Qualifier("uppercaseDtoBean") DataFormatter formatter) {
        this.repository = repository;
        this.formatter = formatter;

    }

    public UserDTO saveUser(UserEntity user){
        UserEntity saved = repository.save(user);
        return formatter.format(saved);

    }

    public List<UserDTO> getAllUsers() {
        List<UserDTO> list = new ArrayList<>();
        for (UserEntity entity : repository.findAll()) {
            list.add(formatter.format(entity));

        }
        return list;
    }

    public String deleteUser(int id){
        repository.deleteById(id);
        return "User delete by Id :" +id;
    }


}
