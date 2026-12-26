package service;

import java.util.List;

import persistence.Post;

public interface PostService {
	
	/**
	 * Find all items.
	 * 
	 * @return list of {@code Post}
	 */
	List<Post> getAll();
	
}
