package com.blogapi.repositories;

import com.blogapi.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import com.blogapi.entities.Category;
import com.blogapi.entities.Post;

import java.util.List;

public interface PostRepo extends JpaRepository<Post,Integer> {

    List<Post> findByCategory(Category category);

    List<Post> findByUser(User user);


}
