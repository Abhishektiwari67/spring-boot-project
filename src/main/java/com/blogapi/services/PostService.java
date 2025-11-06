package com.blogapi.services;

import com.blogapi.entities.Category;
import com.blogapi.entities.Post;
import com.blogapi.payloads.PostDto;

import java.util.List;

public interface PostService {

    //create
    PostDto createPost(PostDto postDto, Integer userId, Integer categoryId);

    //update
    PostDto updatePost(PostDto postDto, Integer PostId);

    //delete
    void deletePost(Integer PostId);

    //get all posts
     List<PostDto>getallPosts(Integer pageNumber,Integer PageSize);

    //get single post
    PostDto getPostById(Integer PostId);

    //get post by user
    List<PostDto> getPostsByUser(Integer userId);

    //get post by category
    List<PostDto> getPostsByCategory(Integer categoryId); //

}
