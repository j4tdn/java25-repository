package entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "t02_item_group")
public class ItemGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "C02_ITEM_GROUP_ID")
    private Integer id;

    @Column(name = "C02_ITEM_GROUP_NAME", nullable = false, unique = true)
    private String name;

    @Column(name = "C02_STATUS", nullable = false)
    private Boolean status;

    @OneToMany(mappedBy = "itemGroup", fetch = FetchType.LAZY)
    private List<Item> items = new ArrayList<>();

    public ItemGroup() {
    }

    public ItemGroup(Integer id, String name, Boolean status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        return "ItemGroup{id=" + id + ", name='" + name + "', status=" + status + "}";
    }
}
