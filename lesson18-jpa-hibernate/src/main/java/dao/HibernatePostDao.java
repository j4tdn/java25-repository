package dao;

import java.util.List;

import persistence.entity.Post;

public class HibernatePostDao extends GenericDao implements PostDao {
	
	private static final String Q_GET_ALL = ""
			+ "SELECT * FROM t51_post";
	
	@Override
	public List<Post> getAll() {
		return openSession()
				.createNativeQuery(Q_GET_ALL, Post.class)
				.getResultList();
	}

}
