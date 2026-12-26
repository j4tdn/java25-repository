package view;

import static utils.PrintUtils.generate;

import java.util.List;

import persistence.Post;
import persistence.Tag;
import service.PostService;
import service.PostServiceImpl;

public class Ex05PostView {

	private static PostService postService;

	static {
		postService = new PostServiceImpl();
	}

	public static void main(String[] args) {
		final List<Post> posts = postService.getAll();
		generate(
		    "6. Liệt kê tất cả các bài đăng trong hệ thống",
		    posts
		);

		posts.stream()
		    .filter(post -> post.getId() == 12L)
		    .findFirst()
		    .ifPresent(post -> {
		        List<Tag> tags = post.getTags();
		        generate(
		            "6.x Liệt kê các thẻ của bài đăng '" + post.getTitle() + "'",
		            tags
		        );
		    });
	}

}
