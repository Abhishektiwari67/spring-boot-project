//package com.blogapi.entities;
//
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Entity
//@Table(name = "comments")
//@NoArgsConstructor
//@Getter
//@Setter
//public class Comment {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private int id;
//
//    private String content;
//
//    @ManyToOne
//    @JoinColumn(name = "post_id")
//    private Post post;
//
//
//    // user id is missing (ManyToOne relation missing for user)
//
//
//
//}
