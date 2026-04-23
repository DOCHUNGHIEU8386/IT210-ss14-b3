package com.example.it210ss14b3.entity;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int stock;

    @Version // 🔥 Optimistic Lock
    private int version;

    // getter/setter
}