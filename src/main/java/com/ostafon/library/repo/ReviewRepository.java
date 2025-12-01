package com.ostafon.library.repo;

import com.ostafon.library.model.entities.Book;
import com.ostafon.library.model.entities.Review;
import com.ostafon.library.model.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByBook(Book book);

    List<Review> findByUser(User user);
}
