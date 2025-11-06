package com.blogapi.controller;


import com.blogapi.payloads.ApiResponse;
import com.blogapi.payloads.UserDto;
import com.blogapi.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    // create user
    @PostMapping("/create")
    public ResponseEntity<UserDto> CreateUser(@Valid @RequestBody UserDto userDto)
    {
    	
        UserDto user2 =	this.userService.createUser(userDto);
		return new ResponseEntity<>(user2,HttpStatus.CREATED);

    }
    
    // get all user
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/getUser")
    public ResponseEntity <List <UserDto>> getAllUser()
    {
    	List<UserDto> user = this.userService.getAllUser();
		return ResponseEntity.ok(this.userService.getAllUser());
    }


    // get user by id
    @GetMapping("/getUser/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Integer userId)
    {
        return ResponseEntity.ok (this.userService.getUserById(userId));

    			//return ResponseEntity.ok(getUser);

    }

    //update user by id
    @PutMapping("/update/{userId}")
    public ResponseEntity<UserDto> updateUserById(@RequestBody UserDto userDto,@PathVariable Integer userId) {

    	UserDto updateUser = this.userService.updateUser(userDto,userId);
    	return ResponseEntity.ok(updateUser);

    }

    //delete user by userId
    @DeleteMapping("/delete/{userId}")
    public ResponseEntity<ApiResponse> deleteById(@PathVariable Integer userId){
    	 this.userService.deleteUser(userId);
		return new ResponseEntity<ApiResponse>(new ApiResponse("User deleted",true),HttpStatus.OK);

    }


    // get user by username
    @GetMapping("/userbyName/{Name}")
    public UserDto getUserByName(@PathVariable String Name){
       UserDto userDto = this.userService.getUserByName(Name);
        return userDto;
    }
    
}
