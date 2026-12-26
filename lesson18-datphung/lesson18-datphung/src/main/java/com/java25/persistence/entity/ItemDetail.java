package com.java25.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "T14_ITEM_DETAIL")
public class ItemDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "C14_ITEM_DETAIL_ID")
    private Long id;


}
