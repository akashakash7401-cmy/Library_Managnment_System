package com.Library_01.entity;					

//package com.libray.Libray_01_Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "book")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;

    private String author;

    private int noOfCopies;

    private Boolean availability;

    @OneToMany(mappedBy = "book")
    private List<Borrow> borrowList;
}


