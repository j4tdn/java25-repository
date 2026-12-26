package persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "t51_post")
public class Post {

	@Id
	@Column(name = "C51_POST_ID")
	private Long id;
	
	@Column(name = "C51_POST_TITLE")
	private String title;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(
		name = "t53_news",
		joinColumns = @JoinColumn(name = "C53_POST_ID", referencedColumnName = "C51_POST_ID"),
		inverseJoinColumns = @JoinColumn(name = "C53_TAG_ID", referencedColumnName = "C52_TAG_ID")
	)
	private List<Tag> tags = new ArrayList<>();
	
	/*
	 * Required JPA/Hibernate constructor
	 */
	
	public Post() {
	}

	public Post(Long id, String title) {
		this.id = id;
		this.title = title;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}
	
	public List<Tag> getTags() {
		return tags;
	}

	public void setTags(List<Tag> tags) {
		this.tags = tags;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Item that)) {
			return false;
		}
		return Objects.equals(getId(), that.getId());
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(getId());
	}

	@Override
	public String toString() {
		return "Post [id=" + id + ", title=" + title + "]";
	}
	
	
}
