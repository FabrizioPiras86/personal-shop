package com.example.expensetracker.dto;

import java.math.BigDecimal;

public class MonthlySummary {

    private int year;
    private int month;
    private BigDecimal total;
    private long count;

    public MonthlySummary(int year, int month, BigDecimal total, long count) {
        this.year = year;
        this.month = month;
        this.total = total;
        this.count = count;
    }

    public int getYear() { return year; }
    public int getMonth() { return month; }
    public BigDecimal getTotal() { return total; }
    public long getCount() { return count; }
}
