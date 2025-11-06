//package com.blogapi.controller;
//
//import com.blogapi.entities.Comment;
//import com.blogapi.entities.Post;
//import com.blogapi.payloads.CommentDto;
//import com.blogapi.services.CategoryService;
//import com.blogapi.services.CommentService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/comment")
//public class CommentController {
//
//
//    @Autowired
//    private CommentService commentService;
//
//
//    // create comment
//    @PostMapping("/post/{postid}/comments")
//    public ResponseEntity<Comment> createComment(@RequestBody Comment comment,
//                                           @PathVariable Integer postid)
//    {
//        Comment createComment =this.commentService.createComment(comment,postid);
//
//        return new ResponseEntity<Comment>(createComment, HttpStatus.CREATED);
//    }
//
//
//}
