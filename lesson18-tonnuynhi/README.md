# Lesson 18 - tonnuynhi

## Cấu trúc thư mục chuẩn khi nộp bài (nhánh `lesson18-exam`)
```text
lesson18-tonnuynhi/
├── pom.xml
├── lesson18-tonnuynhi-ddl.sql
├── README.md
└── src/
    ├── main/
    │   ├── java/
    │   │   └── java25/
    │   │       └── com/
    │   │           ├── Main.java
    │   │           ├── entity/
    │   │           │   ├── Employee.java
    │   │           │   ├── Item.java
    │   │           │   ├── ItemGroup.java
    │   │           │   ├── Order.java
    │   │           │   └── OrderDetail.java
    │   │           ├── repository/
    │   │           │   └── Lesson18Repository.java
    │   │           └── util/
    │   │               └── JpaUtil.java
    │   └── resources/
    │       └── META-INF/
    │           └── persistence.xml
    └── test/
        └── java/
            └── java25/
                └── com/
```

## Cách chạy
1. Chạy file `lesson18-tonnuynhi-ddl.sql` trên MySQL (`java25_shopping`).
2. Cập nhật user/password MySQL trong `src/main/resources/META-INF/persistence.xml`.
3. Chạy `mvn clean compile` hoặc chạy trực tiếp `java25.com.Main` trong IDE.
