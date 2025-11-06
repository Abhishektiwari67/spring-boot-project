//package com.blogapi.Impl;
//
//import com.blogapi.entities.Comment;
//import com.blogapi.entities.Post;
//import com.blogapi.exceptions.ResourceNotFoundException;
//import com.blogapi.repositories.CommentRepo;
//import com.blogapi.repositories.PostRepo;
//import com.blogapi.services.CommentService;
//import org.modelmapper.ModelMapper;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//@Service
//public class CommentServiceImpl implements CommentService {
//
//    @Autowired
//    private PostRepo postRepo;
//
//    @Autowired
//    private CommentRepo commentRepo;
//
//
//    @Autowired
//    private ModelMapper modelMapper;
//
//
//    @Override
//    public Comment createComment(Comment comment, Integer postid) {
//
//        Post post = this.postRepo.findById(postid).orElseThrow(() -> new ResourceNotFoundException("Post","post id", postid));
//
////        Comment comment = this.modelMapper.map(commentDto, Comment.class);
//
//        comment.setPost(post);
//
//        Comment comment1 = this.commentRepo.save(comment);
//
//        return comment1;
//
//       // return this.modelMapper.map(Savedcomment,CommentDto.class);
//
//
//
//
////        public Post createPost(Post post, Integer userId, Integer categoryId) {
////
////            User user = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User","user id", userId));
////
////            Category category = this.categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category","category id", categoryId));
////
////            post.setImageName("dafult.png");
////            post.setAddedDate(new Date());
////
////            post.setUser(user);
////            post.setCategory(category);
////
////            Post newpost  = this.postRepo.save(post);
////
////            return newpost;
//      //  }
//    }
//
//    @Override
//    public void deleteComment(Integer commentId) {
//
//    }
//}
