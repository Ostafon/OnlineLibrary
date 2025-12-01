package com.ostafon.library.model.dto.book;

public class TopBookDto {
    private Long bookId;
    private String title;
    private long borrowCount;

    public TopBookDto() {
    }

    public Long getBookId() {
        return this.bookId;
    }

    public String getTitle() {
        return this.title;
    }

    public long getBorrowCount() {
        return this.borrowCount;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setBorrowCount(long borrowCount) {
        this.borrowCount = borrowCount;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof TopBookDto)) return false;
        final TopBookDto other = (TopBookDto) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$bookId = this.getBookId();
        final Object other$bookId = other.getBookId();
        if (this$bookId == null ? other$bookId != null : !this$bookId.equals(other$bookId)) return false;
        final Object this$title = this.getTitle();
        final Object other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) return false;
        if (this.getBorrowCount() != other.getBorrowCount()) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof TopBookDto;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $bookId = this.getBookId();
        result = result * PRIME + ($bookId == null ? 43 : $bookId.hashCode());
        final Object $title = this.getTitle();
        result = result * PRIME + ($title == null ? 43 : $title.hashCode());
        final long $borrowCount = this.getBorrowCount();
        result = result * PRIME + (int) ($borrowCount >>> 32 ^ $borrowCount);
        return result;
    }

    public String toString() {
        return "TopBookDto(bookId=" + this.getBookId() + ", title=" + this.getTitle() + ", borrowCount=" + this.getBorrowCount() + ")";
    }
}
