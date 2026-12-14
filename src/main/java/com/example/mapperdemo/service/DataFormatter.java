package com.example.mapperdemo.service;

import com.example.mapperdemo.model.UserDTO;
import com.example.mapperdemo.model.UserEntity;

public interface DataFormatter {
    UserDTO format(UserEntity entity);
}
