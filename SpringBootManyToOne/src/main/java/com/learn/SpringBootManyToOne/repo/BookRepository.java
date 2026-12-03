package com.learn.SpringBootManyToOne.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.SpringBootManyToOne.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book,Integer>{

}
