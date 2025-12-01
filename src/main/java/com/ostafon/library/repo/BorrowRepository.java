package com.ostafon.library.repo;

import com.ostafon.library.model.entities.Borrow;
import com.ostafon.library.model.entities.User;
import com.ostafon.library.model.enums.BorrowStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BorrowRepository extends JpaRepository<Borrow, Long> {

    List<Borrow> findByUser(User user);
    long countByUserAndStatus(User user, BorrowStatus status);

    @Query("""
        SELECT b.book.id, b.book.title, COUNT(b)
        FROM Borrow b
        GROUP BY b.book.id, b.book.title
        ORDER BY COUNT(b) DESC
        """)
    List<Object[]> getTopBooks();

    @Query("""
        SELECT b.book.author, COUNT(b)
        FROM Borrow b
        GROUP BY b.book.author
        ORDER BY COUNT(b) DESC
        """)
    List<Object[]> getTopAuthors();


}
