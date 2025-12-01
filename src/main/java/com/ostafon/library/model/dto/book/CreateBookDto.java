package com.ostafon.library.model.dto.book;

import jakarta.validation.constraints.NotBlank;

public class CreateBookDto {

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    @NotBlank
    private String category;

    private Integer year;

    private Integer quantity;

    private String description;

    public CreateBookDto() {
    }

    public @NotBlank String getTitle() {
        return this.title;
    }

    public @NotBlank String getAuthor() {
        return this.author;
    }

    public @NotBlank String getCategory() {
        return this.category;
    }

    public Integer getYear() {
        return this.year;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public String getDescription() {
        return this.description;
    }

    public void setTitle(@NotBlank String title) {
        this.title = title;
    }

    public void setAuthor(@NotBlank String author) {
        this.author = author;
    }

    public void setCategory(@NotBlank String category) {
        this.category = category;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof CreateBookDto)) return false;
        final CreateBookDto other = (CreateBookDto) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$title = this.getTitle();
        final Object other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) return false;
        final Object this$author = this.getAuthor();
        final Object other$author = other.getAuthor();
        if (this$author == null ? other$author != null : !this$author.equals(other$author)) return false;
        final Object this$category = this.getCategory();
        final Object other$category = other.getCategory();
        if (this$category == null ? other$category != null : !this$category.equals(other$category)) return false;
        final Object this$year = this.getYear();
        final Object other$year = other.getYear();
        if (this$year == null ? other$year != null : !this$year.equals(other$year)) return false;
        final Object this$quantity = this.getQuantity();
        final Object other$quantity = other.getQuantity();
        if (this$quantity == null ? other$quantity != null : !this$quantity.equals(other$quantity)) return false;
        final Object this$description = this.getDescription();
        final Object other$description = other.getDescription();
        if (this$description == null ? other$description != null : !this$description.equals(other$description))
            return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof CreateBookDto;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $title = this.getTitle();
        result = result * PRIME + ($title == null ? 43 : $title.hashCode());
        final Object $author = this.getAuthor();
        result = result * PRIME + ($author == null ? 43 : $author.hashCode());
        final Object $category = this.getCategory();
        result = result * PRIME + ($category == null ? 43 : $category.hashCode());
        final Object $year = this.getYear();
        result = result * PRIME + ($year == null ? 43 : $year.hashCode());
        final Object $quantity = this.getQuantity();
        result = result * PRIME + ($quantity == null ? 43 : $quantity.hashCode());
        final Object $description = this.getDescription();
        result = result * PRIME + ($description == null ? 43 : $description.hashCode());
        return result;
    }

    public String toString() {
        return "CreateBookDto(title=" + this.getTitle() + ", author=" + this.getAuthor() + ", category=" + this.getCategory() + ", year=" + this.getYear() + ", quantity=" + this.getQuantity() + ", description=" + this.getDescription() + ")";
    }
}
