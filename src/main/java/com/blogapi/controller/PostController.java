package com.blogapi.controller;

import com.blogapi.entities.Category;
import com.blogapi.entities.Post;
import com.blogapi.entities.User;
import com.blogapi.payloads.ApiResponse;
import com.blogapi.payloads.PostDto;
import com.blogapi.services.PostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/post")
public class PostController {

    @Autowired
    private PostService postService;

    // create post
    @PostMapping("/user/{userId}/category/{categoryId}/post")
    public ResponseEntity<PostDto> CreatePost(@RequestBody PostDto postDto,
                                           @PathVariable Integer userId,
                                           @PathVariable Integer categoryId)
    {
        PostDto createPost =this.postService.createPost(postDto,userId,categoryId);

        return new ResponseEntity<PostDto>(createPost, HttpStatus.CREATED);
    }


    // get post by category
    @GetMapping("/category/{categoryId}/posts")
    public ResponseEntity <List<PostDto>> getPostbyCategory(@PathVariable Integer categoryId)
    {
        List<PostDto> posts = this.postService.getPostsByCategory(categoryId);
        return new ResponseEntity<List<PostDto>>(posts, HttpStatus.OK);

    }

    // get post by user
    @GetMapping("/user/{userId}/posts")
    public ResponseEntity <List<PostDto>> getPostByUser(@PathVariable Integer userId)
    {
        List<PostDto> posts = this.postService.getPostsByUser(userId);
        return new ResponseEntity<List<PostDto>>(posts, HttpStatus.OK);

    }

    //get all posts
    @GetMapping("/posts")
    public ResponseEntity <List<PostDto>> getallPosts(@RequestParam (value = "pageNumber", defaultValue = "0",required = false) Integer pageNumber,
                                                   @RequestParam (value = "pageSize", defaultValue = "2",required = false ) Integer pageSize)
    {
        List<PostDto> posts = this.postService.getallPosts(pageNumber,pageSize);
        return new ResponseEntity<List<PostDto>>(posts, HttpStatus.OK);

    }

    //get post by id
    @GetMapping("/posts/{PostId}")
    public ResponseEntity<PostDto> getPostById(@PathVariable Integer PostId)
    {
        PostDto posts = this.postService.getPostById(PostId);
        return new ResponseEntity<PostDto>(posts, HttpStatus.OK);
    }

    //update post
    @PutMapping("/update/{PostId}")
    public ResponseEntity<PostDto> updatePost (@RequestBody PostDto postDto, @PathVariable Integer PostId) {

        PostDto updatePost = this.postService.updatePost(postDto, PostId);
        return new ResponseEntity<PostDto>(updatePost, HttpStatus.OK);
        //return ResponseEntity.ok(updatePost);
    }


    //delete post
    @DeleteMapping("/delete/{PostId}")
    public ResponseEntity<ApiResponse> deletePost (@PathVariable Integer PostId) {
        this.postService.deletePost(PostId);
        return new ResponseEntity<ApiResponse>(new ApiResponse("Post deleted", true), HttpStatus.OK);
    }

}
