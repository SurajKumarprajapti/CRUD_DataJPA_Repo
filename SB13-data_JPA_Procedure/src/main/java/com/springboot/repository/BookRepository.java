package com.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import com.springboot.entity.BooK;
import com.springboot.entity.BookPk;

public interface BookRepository extends JpaRepository<BooK, BookPk>{
	
	// Use procedure name as method name
	@Procedure
	Integer get_cout_of_books(Double bookprice);
	
	//Using Stored @Procedutre using by other method name
	// And use attribute to pass procedure name
	@Procedure(procedureName = "get_cout_of_books")
	Integer getBookCount(Double bookprice);
	
	//Using @NamedStroredPricesrQuery annotation
	@Procedure(name="getBookCountByPrice")
	Integer getCountByPrice(@Param("price") Double bookprice);
	
	//Using @Query Annotation
	@Query(value = "call get_books_by_price(:price)", nativeQuery = true)
	List<BooK> getBooKListByPrice(@Param("price") Double bookprice);
	
}
