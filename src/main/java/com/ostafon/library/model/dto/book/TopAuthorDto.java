package com.ostafon.library.model.dto.book;

public class TopAuthorDto {
    private String author;
    private long borrowCount;

    public TopAuthorDto() {
    }

    public String getAuthor() {
        return this.author;
    }

    public long getBorrowCount() {
        return this.borrowCount;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBorrowCount(long borrowCount) {
        this.borrowCount = borrowCount;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof TopAuthorDto)) return false;
        final TopAuthorDto other = (TopAuthorDto) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$author = this.getAuthor();
        final Object other$author = other.getAuthor();
        if (this$author == null ? other$author != null : !this$author.equals(other$author)) return false;
        if (this.getBorrowCount() != other.getBorrowCount()) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof TopAuthorDto;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $author = this.getAuthor();
        result = result * PRIME + ($author == null ? 43 : $author.hashCode());
        final long $borrowCount = this.getBorrowCount();
        result = result * PRIME + (int) ($borrowCount >>> 32 ^ $borrowCount);
        return result;
    }

    public String toString() {
        return "TopAuthorDto(author=" + this.getAuthor() + ", borrowCount=" + this.getBorrowCount() + ")";
    }
}
