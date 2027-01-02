package persistence.entity;

import java.util.Objects;

import enumeration.SizeName;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "t04_size")
public class Size {

	@Id
	@Column(name = "C04_SIZE_ID")
	private Long id;

	@Enumerated(EnumType.STRING)
	@Column(name = "C04_SIZE_NAME")
	private SizeName name;

	@Column(name = "C04_GENDER")
	private boolean gender;

	@Column(name = "C04_SIZE_DESC")
	private String desc;

	/**
	 * Required JPA/Hibernate constructor
	 */
	public Size() {
	}

	public Size(Long id, SizeName name, boolean gender, String desc) {
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.desc = desc;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public SizeName getName() {
		return name;
	}

	public void setName(SizeName name) {
		this.name = name;
	}

	public boolean getGender() {
		return gender;
	}

	public void setGender(boolean gender) {
		this.gender = gender;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Size that)) {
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
		return "Size [id=" + id + ", name=" + name + ", gender=" + gender + ", desc=" + desc + "]";
	}
	
}
