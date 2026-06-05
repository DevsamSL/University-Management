package com.bootcamp.book;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByTitleAndAuthor(String title, String author);

    boolean existsByTitleAndAuthorAndIdIsNot(String title, String author, Long id);
}
