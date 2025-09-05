package com.springboot;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.springboot.entity.BooK;
import com.springboot.service.BookServiceImpl;

@SpringBootApplication
public class Sb13DataJpaProcedureApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Sb13DataJpaProcedureApplication.class, args);
		BookServiceImpl bookService = context.getBean(BookServiceImpl.class);
		
		Integer getcoutofbooks = bookService.getcoutofbooks(10000.00);
		System.out.println("getcoutofbooks "+getcoutofbooks);
		
		Integer bookCount = bookService.getBookCount(10000.00);
		System.out.println("bookCount "+bookCount);
		
		Integer countByPrice = bookService.getCountByPrice(10000.00);
		System.out.println("countByPrice "+countByPrice);
		
		List<BooK> booKListByPrice = bookService.getBooKListByPrice(10000.00);
		booKListByPrice.forEach(System.out::println);
	}

}
