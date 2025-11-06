package com.blogapi.repositories;

import com.blogapi.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UserRepo extends JpaRepository<User,Integer> {


    User findByName(String name);

    Optional<User> findByEmail(String email);

 //   User findById(Integer id);

}
