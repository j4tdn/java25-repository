package service;

import java.util.List;

import persistence.entity.Post;

public interface PostService {
	
	/**
	 * Find all posts.
	 * 
	 * @return list of {@code Post}
	 */
	List<Post> getAll();
	
}
