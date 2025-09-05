package com.springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.springboot.entity.BooK;
import com.springboot.repository.BookRepository;

import jakarta.transaction.Transactional;

@Service
public class BookServiceImpl{
	
	private BookRepository bookRepo;
	
	public BookServiceImpl(BookRepository bookRepo) {
		super();
		this.bookRepo = bookRepo;
	}


	public Integer getcoutofbooks(Double bookprice) {
		return bookRepo.get_cout_of_books(bookprice);
	}


	public Integer getBookCount(Double bookprice) {
		return bookRepo.getBookCount(bookprice);
	}


	@Transactional
	public Integer getCountByPrice(Double bookprice) {
		return bookRepo.getCountByPrice(bookprice);
	}
	
	public List<BooK> getBooKListByPrice(Double bookprice) {
		return bookRepo.getBooKListByPrice(bookprice);
	}

}
