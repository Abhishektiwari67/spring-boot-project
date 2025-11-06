package com.blogapi.services;

import com.blogapi.payloads.UserDto;

import java.util.List;


public interface UserService {

    UserDto registerNewUser(UserDto user);

    public UserDto createUser (UserDto userDto);

    List<UserDto>getAllUser();

    public UserDto getUserById(Integer userId);

    public UserDto getUserByName(String user);

    UserDto updateUser(UserDto userDto,Integer userId);

     void deleteUser(Integer userId);
    
    
    
}
