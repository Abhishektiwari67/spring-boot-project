package com.blogapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogapi.entities.Category;
import com.blogapi.entities.User;

public interface CategoryRepo extends JpaRepository<Category,Integer>{

  //  Category findByCategorytitle(String categorytitle);

}
