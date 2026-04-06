package com.example.expensetracker.dto;

import java.math.BigDecimal;

public class CategorySummary {

    private Long categoryId;
    private String categoryName;
    private String color;
    private BigDecimal total;
    private long count;

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public long getCount() { return count; }
    public void setCount(long count) { this.count = count; }
}
