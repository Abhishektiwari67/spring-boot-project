package com.blogapi.Impl;

import com.blogapi.entities.Category;
import com.blogapi.entities.User;
import com.blogapi.exceptions.ResourceNotFoundException;
import com.blogapi.payloads.CategoryDto;
import com.blogapi.payloads.UserDto;
import com.blogapi.repositories.CategoryRepo;
import com.blogapi.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category category = this.modelMapper.map(categoryDto,Category.class);
        Category SavedUser = this.categoryRepo.save(category);
        return this.modelMapper.map(SavedUser,CategoryDto.class);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto,Integer categoryId) {
        Category category = this.categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category","Category id", categoryId));

        category.setCategoryDescription(categoryDto.getCategoryDescription());
        category.setCategoryTitle(categoryDto.getCategoryTitle());

        Category updateUser = this.categoryRepo.save(category);

        return this.modelMapper.map(updateUser,CategoryDto.class);
    }

//    @Override
//    public Category getCategorybyTitle(String categoryTitle) {
//        return this.categoryRepo.findByCategorytitle(categoryTitle);
//
//    }

    @Override
    public void deleteCategory(Integer categoryId) {
        Category deleteCategory = this.categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException ("Category","category Id", categoryId));
        this.categoryRepo.delete(deleteCategory);
    }

    @Override
    public CategoryDto getCategory(Integer categoryId) {
        Category getcategory = this.categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException ("Category","Category id", categoryId));
        return this.modelMapper.map(getcategory,CategoryDto.class);
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        List<Category> categories = this.categoryRepo.findAll();
        List <CategoryDto> categorie =categories.stream().map((Category) -> this.modelMapper.map(Category,CategoryDto.class)).collect(Collectors.toList());
        return categorie;
    }
}
