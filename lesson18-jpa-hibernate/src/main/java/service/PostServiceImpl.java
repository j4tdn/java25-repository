package service;

import java.util.List;

import dao.HibernatePostDao;
import dao.PostDao;
import persistence.entity.Post;

public class PostServiceImpl implements PostService {
	
	private final PostDao postDao;
	
	public PostServiceImpl() {
		postDao = new HibernatePostDao();
	}
	
	@Override
	public List<Post> getAll() {
		return postDao.getAll();
	}
	
}
