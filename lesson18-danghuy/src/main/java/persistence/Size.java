package persistence;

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

    public Size() {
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
    public String toString() {
        return "Size [id=" + id + ", name=" + name + ", gender=" + gender
                + ", desc=" + desc + "]";
    }
}
