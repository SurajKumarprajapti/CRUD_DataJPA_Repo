package com.springboot.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureParameter;
import jakarta.persistence.Table;

@Entity
@Table(name = "book_info")
@NamedStoredProcedureQuery(name = "getBookCountByPrice", procedureName = "get_cout_of_books", parameters = {
		@StoredProcedureParameter(mode = ParameterMode.IN, name = "price", type = Double.class),
		@StoredProcedureParameter(mode = ParameterMode.OUT, name = "total", type = Integer.class)
})

public class BooK {

	@EmbeddedId
	private BookPk bookpk;
	private Double bookPrice;
	private String bookAuthor;

	public BooK() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BooK(BookPk bookpk, Double bookPrice, String bookAuthor) {
		super();
		this.bookpk = bookpk;
		this.bookPrice = bookPrice;
		this.bookAuthor = bookAuthor;
	}

	public BookPk getBookpk() {
		return bookpk;
	}

	public void setBookpk(BookPk bookpk) {
		this.bookpk = bookpk;
	}

	public Double getBookPrice() {
		return bookPrice;
	}

	public void setBookPrice(Double bookPrice) {
		this.bookPrice = bookPrice;
	}

	public String getBookAuthor() {
		return bookAuthor;
	}

	public void setBookAuthor(String bookAuthor) {
		this.bookAuthor = bookAuthor;
	}

	@Override
	public String toString() {
		return "BooK [bookpk=" + bookpk + ", bookPrice=" + bookPrice + ", bookAuthor=" + bookAuthor + "]";
	}

}
