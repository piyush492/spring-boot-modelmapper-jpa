package com.example.mapperdemo.service;

import com.example.mapperdemo.model.UserDTO;
import com.example.mapperdemo.model.UserEntity;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SafeDtoFormatter implements DataFormatter {

    private final ModelMapper modelMapper;

    @Autowired
    public SafeDtoFormatter(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public UserDTO format(UserEntity entity){
        return modelMapper.map(entity, UserDTO.class);
    }
}
