package com.blogapi.Impl;

import com.blogapi.config.AppConstants;
import com.blogapi.entities.Role;
import com.blogapi.entities.User;
import com.blogapi.exceptions.ResourceNotFoundException;
import com.blogapi.payloads.UserDto;
import com.blogapi.repositories.RoleRepo;
import com.blogapi.repositories.UserRepo;
import com.blogapi.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private RoleRepo roleRepo;


	@Override
	public UserDto registerNewUser(UserDto userDto) {
		User user = this.modelMapper.map(userDto,User.class);

		//encoded password
		user.setPassword(this.passwordEncoder.encode(user.getPassword()));

		//role
		Role role = this.roleRepo.findById(AppConstants.NORMAL_USER).get();
		user.getRoles().add(role);
		User newUser =this.userRepo.save(user);


		return this.modelMapper.map(newUser,UserDto.class);
	}

	@Override
    public UserDto createUser(UserDto userDto) {
		User user = this.dtoToUser(userDto);
        User SavedUser = this.userRepo.save(user);
        return this.userToDto(SavedUser);
    }
    

    @Override
	public List<UserDto> getAllUser() {
		// TODO Auto-generated method stub
		List<User> users = this.userRepo.findAll();
		List<UserDto> userDtos = users.stream().map(user -> this.userToDto(user)).collect(Collectors.toList());
		return userDtos;
	}


	@Override
	public UserDto getUserById(Integer userId) {
		// TODO Auto-generated method stub
		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException ("User","id", userId));

		return this.userToDto(user);
	}

	@Override
	public UserDto getUserByName(String Name) {

		User user = this.userRepo.findByName(Name);

		return this.userToDto(user);
	}

	@Override
	public UserDto updateUser(UserDto userDto, Integer userId) {
		// TODO Auto-generated method stub
		User user1 = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException ("User","id", userId));

		user1.setName(userDto.getName());
		user1.setEmail(userDto.getEmail());
		user1.setPassword(userDto.getPassword());
		user1.setAbout(userDto.getAbout());

		User updateUser = this.userRepo.save(user1);
		UserDto UserDto = this.userToDto(updateUser);
		return UserDto;
	}


	@Override
	public void deleteUser(Integer userId) {
		// TODO Auto-generated method stub

		User user = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException ("User","id", userId));
		this.userRepo.delete(user);
	}



	private User dtoToUser(UserDto userDto) {
		User user =this.modelMapper.map(userDto,User.class);

//		User user = new User();
//		user.setEmail(userDto.getEmail());
//		user.setName(userDto.getName());
//		user.setId(userDto.getId());
//		user.setAbout(userDto.getAbout());
//		user.setPassword(userDto.getPassword());
		return user;
	}

	public UserDto userToDto(User user){

		UserDto userDto = this.modelMapper.map(user,UserDto.class);
//		UserDto userDto = new UserDto();
//		userDto.setEmail(user.getEmail());
//		userDto.setId(user.getId());
//		userDto.setName(user.getName());
//		userDto.setAbout(user.getAbout());
//		userDto.setPassword(user.getPassword());
		return userDto;
	}

}
