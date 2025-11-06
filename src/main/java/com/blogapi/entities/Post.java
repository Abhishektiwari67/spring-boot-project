package com.blogapi.entities;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "posts")
@NoArgsConstructor
@Getter
@Setter
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer postId;

    @Column(name = "post_Title", length =100, nullable = false)
    private String title;

    private String content;

    private String imageName;

    private Integer addedDate;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

	public void setAddedDate(Date date) {
		// TODO Auto-generated method stub

	}
//
//    @OneToMany(mappedBy ="post",cascade = CascadeType.ALL)
//    private Set<Comment> comments = new HashSet<Comment>();


//@OneToMany(mappedBy ="post",cascade = CascadeType.ALL)
//@JsonManagedReference
//	private List<Comment> posts= new ArrayList<>();


}
