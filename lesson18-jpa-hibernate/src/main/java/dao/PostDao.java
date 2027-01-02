package dao;

import java.util.List;

import persistence.entity.Post;

public interface PostDao {
	
	/**
	 * Find all posts
	 * 
	 * @return {@code list of Post}
	 */
	List<Post> getAll();
	
}
