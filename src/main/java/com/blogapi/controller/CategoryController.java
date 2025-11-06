package com.blogapi.controller;

import com.blogapi.entities.Category;
import com.blogapi.entities.User;
import com.blogapi.payloads.ApiResponse;
import com.blogapi.payloads.CategoryDto;
import com.blogapi.services.CategoryService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;


    //create
        @PostMapping ("/create")
        public ResponseEntity<CategoryDto> CreateCategory(@Valid @RequestBody CategoryDto categoryDto) {
        CategoryDto CreateCategory = this.categoryService.createCategory(categoryDto);
        return new ResponseEntity<CategoryDto>(CreateCategory, HttpStatus.CREATED);
    }


    //getAll categories
    @GetMapping("/getCategory")
    public ResponseEntity <List<CategoryDto>> getAllCategory()
    {
        List<CategoryDto> categories = this.categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }


    //get by id
    @GetMapping("/getCategory/{categoryId}")
    public ResponseEntity<CategoryDto> getCategoryId(@PathVariable Integer categoryId)
    {
        CategoryDto getCategory = this.categoryService.getCategory(categoryId);
       // return ResponseEntity.ok(getCategory);
        return new ResponseEntity<CategoryDto>(getCategory,HttpStatus.OK);
    }

    //get category by title
//    @GetMapping("/getCategory/{title}")
//    public Category getCategorybyTitle (@PathVariable String categoryTitle){
//        Category category= this.categoryService.getCategorybyTitle(categoryTitle);
//        return category;
//
//    }

    //update
        @PutMapping("/update/{categoryId}")
        public ResponseEntity<CategoryDto> updateCategoryById (@RequestBody CategoryDto categoryDto, @PathVariable Integer categoryId) {

        CategoryDto updateCategory = this.categoryService.updateCategory(categoryDto, categoryId);
        return new ResponseEntity<CategoryDto>(updateCategory,HttpStatus.OK);
    }

        //delete
        @DeleteMapping("/delete/{categoryId}")
        public ResponseEntity<ApiResponse> deleteCategoryById (@PathVariable Integer categoryId){
            this.categoryService.deleteCategory(categoryId);
            return new ResponseEntity<ApiResponse>(new ApiResponse("Category deleted", true), HttpStatus.OK);

        }





}
