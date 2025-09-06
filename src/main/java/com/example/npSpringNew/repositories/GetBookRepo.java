package com.example.npSpringNew.repositories;

import com.example.npSpringNew.entity.Book;
import com.example.npSpringNew.entity.Contact;
import com.example.npSpringNew.entity.Offer;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Repository
@Qualifier(value = "GetBookRepo")
public interface GetBookRepo extends JpaRepository<Book,Long> {
@Transactional
    @Modifying

    @Query(value = "SELECT n.* FROM book n ORDER BY n.id DESC",nativeQuery = true)
    List<Book> findBy_allBook();

    @Query(value = "SELECT n.* FROM book n WHERE n.id = :id ORDER BY n.id DESC",nativeQuery = true)
    List<Book> findBy_id(@RequestParam("id") int id);

    @Query(value = "SELECT n.* FROM book n WHERE n.genre LIKE CONCAT('%', :category, '%') ORDER BY n.id DESC",nativeQuery = true)
    List<Book> findBy_category(@RequestParam("category") String category);



}
