package com.blogapi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
@NoArgsConstructor
@Getter
@Setter
public class Category {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank
	//@Size(min = 4,  message = "can not be empty")
	@Column(name = "title")
	private String categoryTitle;

	@Column(name = "description")
	private String categoryDescription;

	//catetory to post OneToMany realation missing

	@OneToMany(mappedBy ="category",cascade = CascadeType.ALL)
	private List<Post> posts= new ArrayList<>();

//	@OneToMany
//	@JoinColumn(name = "post_id")
//	private List<Post> posts = new ArrayList<>();
//
//	public List<Post> getPosts() {
//		return posts;
//	}
//
//	public void setPosts(List<Post> posts) {
//		this.posts = posts;
//	}
//	@OneToMany(fetch = FetchType.LAZY)
//	@JoinTable(	name = "posts",
//			joinColumns = @JoinColumn(name = "category_id"),
//			inverseJoinColumns = @JoinColumn(name = "posts_post_id"))
//	private List<Post> posts = new ArrayList<>();
//
//	public List<Post> getPosts() {
//		return posts;
//	}
//
//	public void setPosts(List<Post> posts) {
//		this.posts = posts;
//	}
	//



}
