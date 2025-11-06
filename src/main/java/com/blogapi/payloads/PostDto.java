package com.blogapi.payloads;

import com.blogapi.entities.Category;
import com.blogapi.entities.User;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class PostDto {

    private String postId;

    private String title;

    private String content;

    private CategoryDto category;

    private UserDto user;
}
