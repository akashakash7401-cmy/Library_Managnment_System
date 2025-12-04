package com.Library_01.entity;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "borrow")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Borrow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int borrowId;

    private Date borrowDate;
    private Date returnDate;
    private Date dueDate;

    @ManyToOne
    @JsonBackReference("book-borrow")
    @JoinColumn(name = "book_id")
    private Book book;	

    @ManyToOne
    @JsonBackReference("user-borrow")
    @JoinColumn(name = "user_id")
    private User user;

//
//public Borrow(int borrowId, Date borrowDate, Date returnDate, Date dueDate, Book book, User users) {
//    super();
//    this.borrowId = borrowId;
//    this.borrowDate = borrowDate;
//    this.returnDate = returnDate;
//    this.dueDate = dueDate;
//    this.book = book;
//    this.user = users;	
}



	// TODO Auto-generated method stub
	



