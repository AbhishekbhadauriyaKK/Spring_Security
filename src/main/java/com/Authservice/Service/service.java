package com.Authservice.Service;

import com.Authservice.APIResponse.APIResponse;
import com.Authservice.Entity.UserEntity;
import com.Authservice.Repository.UserEntityRepository;
import com.Authservice.UserDTO.UserDTO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class service {

    @Autowired
    private UserEntityRepository userEntityRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


     public APIResponse<String > register(UserDTO dto){

         if (userEntityRepository.existsByUsername(dto.getUsername())) {
             APIResponse<String> response= new APIResponse<>();
             response.setMessage("Registration Failed");
             response.setStatus(500);
             response.setData("username already exists");
             return response;
         }
         if(userEntityRepository.existsByEmail(dto.getEmail())){
             APIResponse<String> response= new APIResponse<>();
             response.setMessage("Registration Failed");
             response.setData("Email already exists");
             response.setStatus(500);
             return response;
         }
         UserEntity user= new UserEntity();
         BeanUtils.copyProperties(dto,user);
         user.setPassword(passwordEncoder.encode(dto.getPassword()));

         userEntityRepository.save(user);
         APIResponse<String> response= new APIResponse<>();
         response.setData("Registration confirm");
         response.setMessage("user is created");
         response.setStatus(201);
         return response;


     }

}
