package com.ostafon.library.model.dto.admin;

import com.ostafon.library.model.dto.book.TopAuthorDto;
import com.ostafon.library.model.dto.book.TopBookDto;

import java.util.List;

public class AdminStatsDto {
    private long usersCount;
    private long booksCount;
    private long borrowsCount;

    private List<TopBookDto> topBooks;
    private List<TopAuthorDto> topAuthors;

    public AdminStatsDto() {
    }

    public long getUsersCount() {
        return this.usersCount;
    }

    public long getBooksCount() {
        return this.booksCount;
    }

    public long getBorrowsCount() {
        return this.borrowsCount;
    }

    public List<TopBookDto> getTopBooks() {
        return this.topBooks;
    }

    public List<TopAuthorDto> getTopAuthors() {
        return this.topAuthors;
    }

    public void setUsersCount(long usersCount) {
        this.usersCount = usersCount;
    }

    public void setBooksCount(long booksCount) {
        this.booksCount = booksCount;
    }

    public void setBorrowsCount(long borrowsCount) {
        this.borrowsCount = borrowsCount;
    }

    public void setTopBooks(List<TopBookDto> topBooks) {
        this.topBooks = topBooks;
    }

    public void setTopAuthors(List<TopAuthorDto> topAuthors) {
        this.topAuthors = topAuthors;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof AdminStatsDto)) return false;
        final AdminStatsDto other = (AdminStatsDto) o;
        if (!other.canEqual((Object) this)) return false;
        if (this.getUsersCount() != other.getUsersCount()) return false;
        if (this.getBooksCount() != other.getBooksCount()) return false;
        if (this.getBorrowsCount() != other.getBorrowsCount()) return false;
        final Object this$topBooks = this.getTopBooks();
        final Object other$topBooks = other.getTopBooks();
        if (this$topBooks == null ? other$topBooks != null : !this$topBooks.equals(other$topBooks)) return false;
        final Object this$topAuthors = this.getTopAuthors();
        final Object other$topAuthors = other.getTopAuthors();
        if (this$topAuthors == null ? other$topAuthors != null : !this$topAuthors.equals(other$topAuthors))
            return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof AdminStatsDto;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $usersCount = this.getUsersCount();
        result = result * PRIME + (int) ($usersCount >>> 32 ^ $usersCount);
        final long $booksCount = this.getBooksCount();
        result = result * PRIME + (int) ($booksCount >>> 32 ^ $booksCount);
        final long $borrowsCount = this.getBorrowsCount();
        result = result * PRIME + (int) ($borrowsCount >>> 32 ^ $borrowsCount);
        final Object $topBooks = this.getTopBooks();
        result = result * PRIME + ($topBooks == null ? 43 : $topBooks.hashCode());
        final Object $topAuthors = this.getTopAuthors();
        result = result * PRIME + ($topAuthors == null ? 43 : $topAuthors.hashCode());
        return result;
    }

    public String toString() {
        return "AdminStatsDto(usersCount=" + this.getUsersCount() + ", booksCount=" + this.getBooksCount() + ", borrowsCount=" + this.getBorrowsCount() + ", topBooks=" + this.getTopBooks() + ", topAuthors=" + this.getTopAuthors() + ")";
    }
}
