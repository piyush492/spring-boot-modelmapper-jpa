package com.example.mapperdemo.service;


import com.example.mapperdemo.model.UserDTO;
import com.example.mapperdemo.model.UserEntity;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component("uppercaseDtoBean")
public class MaskedFormatter implements DataFormatter {

    private final ModelMapper modelMapper;

    public MaskedFormatter(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;

    }

    @Override
    public UserDTO format(UserEntity entity){
        UserDTO dto = modelMapper.map(entity, UserDTO.class);
        if(dto.getFullName() != null){
            dto.setFullName(dto.getFullName().toUpperCase());
        }
        return dto;
    }
}
