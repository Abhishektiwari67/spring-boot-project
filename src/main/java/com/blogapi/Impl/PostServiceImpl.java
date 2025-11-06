package com.blogapi.Impl;

import com.blogapi.entities.Category;
import com.blogapi.entities.Post;
import com.blogapi.entities.User;
import com.blogapi.exceptions.ResourceNotFoundException;
import com.blogapi.payloads.PostDto;
import com.blogapi.repositories.CategoryRepo;
import com.blogapi.repositories.PostRepo;
import com.blogapi.repositories.UserRepo;
import com.blogapi.services.PostService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {


    @Autowired
    private PostRepo postRepo;

    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private UserRepo userRepo;


    @Autowired
    private ModelMapper modelMapper;


    @Override
    public PostDto createPost(PostDto postDto, Integer userId, Integer categoryId) {

        User user = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User","user id", userId));

        Category category = this.categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category","category id", categoryId));

        Post post = this.modelMapper.map(postDto,Post.class);
        post.setImageName("dafult.png");
        post.setAddedDate(new Date());

        post.setUser(user);
        post.setCategory(category);

        Post newpost  = this.postRepo.save(post);

        return this.modelMapper.map(newpost,PostDto.class);
    }

    @Override
    public PostDto updatePost(PostDto postDto, Integer PostId) {
        Post post = this.postRepo.findById(PostId)
                .orElseThrow(() -> new ResourceNotFoundException("Post","Post Id", PostId));

        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
      //  updatePost.setImageName(postDto.getImageName());

        Post updatePost = this.postRepo.save(post);

        return this.modelMapper.map(updatePost,PostDto.class);
       // return null;
    }

    @Override
    public void deletePost(Integer PostId) {
        Post post = this.postRepo.findById(PostId).orElseThrow(() -> new ResourceNotFoundException ("Post","Post Id", PostId));
        this.postRepo.delete(post);

    }

    @Override
    public List<PostDto> getallPosts(Integer pageNumber,Integer PageSize) {

        PageRequest page  = PageRequest.of(pageNumber, PageSize);

        Page <Post> pagePost = this.postRepo.findAll(page);
        List<PostDto> posts = pagePost.stream().map((post) ->  this.modelMapper.map(post,PostDto.class)).collect(Collectors.toList());;
        return posts;

    }

    @Override
    public PostDto getPostById(Integer PostId) {
        Post post =this.postRepo.findById(PostId)
                .orElseThrow(() -> new ResourceNotFoundException ("Post","Post id", PostId));
        return this.modelMapper.map(post,PostDto.class);
    }

    @Override
    public List<PostDto> getPostsByUser(Integer userId) {
        User user = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User","user id", userId));
        List<Post> posts = (List<Post>) this.postRepo.findByUser(user);

        List<PostDto> postDtos = posts.stream().map((post) ->  this.modelMapper.map(post,PostDto.class)).collect(Collectors.toList());

        return postDtos;
        //return null;
    }

    @Override
    public List<PostDto> getPostsByCategory(Integer categoryId) {

        Category category = this.categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category","category id", categoryId));
        List<Post> posts = (List<Post>) this.postRepo.findByCategory(category);

        List<PostDto> postDtos = posts.stream().map((post) ->  this.modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
        return postDtos;

    }

}
