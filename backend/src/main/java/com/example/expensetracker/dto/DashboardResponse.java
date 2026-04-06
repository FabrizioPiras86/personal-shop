package com.example.expensetracker.dto;

import java.math.BigDecimal;

public class DashboardResponse {

    private BigDecimal currentMonthTotal;
    private long currentMonthCount;
    private String topCategory;
    private BigDecimal topCategoryTotal;
    private BigDecimal overallTotal;
    private int currentMonth;
    private int currentYear;

    public DashboardResponse(BigDecimal currentMonthTotal, long currentMonthCount,
                             String topCategory, BigDecimal topCategoryTotal,
                             BigDecimal overallTotal, int currentMonth, int currentYear) {
        this.currentMonthTotal = currentMonthTotal;
        this.currentMonthCount = currentMonthCount;
        this.topCategory = topCategory;
        this.topCategoryTotal = topCategoryTotal;
        this.overallTotal = overallTotal;
        this.currentMonth = currentMonth;
        this.currentYear = currentYear;
    }

    public BigDecimal getCurrentMonthTotal() { return currentMonthTotal; }
    public long getCurrentMonthCount() { return currentMonthCount; }
    public String getTopCategory() { return topCategory; }
    public BigDecimal getTopCategoryTotal() { return topCategoryTotal; }
    public BigDecimal getOverallTotal() { return overallTotal; }
    public int getCurrentMonth() { return currentMonth; }
    public int getCurrentYear() { return currentYear; }
}
