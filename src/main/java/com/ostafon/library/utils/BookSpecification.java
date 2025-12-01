package com.ostafon.library.utils;

import com.ostafon.library.model.entities.Book;
import org.springframework.data.jpa.domain.Specification;

public class BookSpecification {

    public static Specification<Book> hasTitle(String title) {
        return (root, query, cb) ->
                title == null ? null :
                        cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%");
    }

    public static Specification<Book> hasAuthor(String author) {
        return (root, query, cb) ->
                author == null ? null :
                        cb.like(cb.lower(root.get("author")), "%" + author.toLowerCase() + "%");
    }

    public static Specification<Book> hasCategory(String category) {
        return (root, query, cb) ->
                category == null ? null :
                        cb.equal(cb.lower(root.get("category")), category.toLowerCase());
    }

    public static Specification<Book> hasYear(Integer year) {
        return (root, query, cb) ->
                year == null ? null :
                        cb.equal(root.get("year"), year);
    }
}
