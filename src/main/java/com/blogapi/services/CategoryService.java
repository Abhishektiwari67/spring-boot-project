package com.blogapi.services;

import com.blogapi.entities.Category;
import com.blogapi.payloads.CategoryDto;

import java.util.List;



public interface CategoryService {

	//create
	CategoryDto createCategory(CategoryDto categoryDto);

	//update
    CategoryDto updateCategory(CategoryDto categoryDto,Integer categoryId);

//	//get category by title
//	public Category getCategorybyTitle(String categoryTitle);

	//delete
    void deleteCategory(Integer categoryId);

	//get
    CategoryDto getCategory(Integer categoryId);

	//getAll
    List<CategoryDto> getAllCategories();




}
