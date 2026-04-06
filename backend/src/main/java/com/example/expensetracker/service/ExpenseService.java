package com.example.expensetracker.service;

import com.example.expensetracker.dto.CategorySummary;
import com.example.expensetracker.dto.DashboardResponse;
import com.example.expensetracker.dto.ExpenseRequest;
import com.example.expensetracker.dto.MonthlySummary;
import com.example.expensetracker.exception.BusinessException;
import com.example.expensetracker.exception.ResourceNotFoundException;
import com.example.expensetracker.model.Category;
import com.example.expensetracker.model.Expense;
import com.example.expensetracker.repository.CategoryRepository;
import com.example.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseService(ExpenseRepository expenseRepository, CategoryRepository categoryRepository) {
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Expense> findAll(Integer year, Integer month, Long categoryId,
                                  LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findAll().stream()
                .filter(e -> year == null || e.getExpenseDate().getYear() == year)
                .filter(e -> month == null || e.getExpenseDate().getMonthValue() == month)
                .filter(e -> categoryId == null || categoryId.equals(e.getCategoryId()))
                .filter(e -> startDate == null || !e.getExpenseDate().isBefore(startDate))
                .filter(e -> endDate == null || !e.getExpenseDate().isAfter(endDate))
                .sorted(Comparator.comparing(Expense::getExpenseDate).reversed())
                .collect(Collectors.toList());
    }

    public Expense findById(Long id) {
        return expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found: " + id));
    }

    public Expense create(ExpenseRequest request) {
        Category category = resolveActiveCategory(request.getCategoryId());
        Expense expense = buildExpense(new Expense(), request, category);
        return expenseRepository.save(expense);
    }

    public Expense update(Long id, ExpenseRequest request) {
        Expense expense = findById(id);
        Category category = resolveActiveCategory(request.getCategoryId());
        buildExpense(expense, request, category);
        return expenseRepository.save(expense);
    }

    public void delete(Long id) {
        findById(id);
        expenseRepository.deleteById(id);
    }

    public MonthlySummary getMonthlySummary(int year, int month) {
        List<Expense> expenses = filterByMonth(year, month);
        BigDecimal total = sum(expenses);
        return new MonthlySummary(year, month, total, expenses.size());
    }

    public List<CategorySummary> getCategorySummary(int year, int month) {
        List<Expense> expenses = filterByMonth(year, month);

        Map<Long, List<Expense>> byCategory = expenses.stream()
                .collect(Collectors.groupingBy(Expense::getCategoryId));

        return byCategory.entrySet().stream()
                .map(entry -> {
                    Long catId = entry.getKey();
                    List<Expense> group = entry.getValue();
                    Category cat = categoryRepository.findById(catId).orElse(null);

                    CategorySummary summary = new CategorySummary();
                    summary.setCategoryId(catId);
                    summary.setCategoryName(group.get(0).getCategoryName());
                    summary.setColor(cat != null ? cat.getColor() : null);
                    summary.setTotal(sum(group));
                    summary.setCount(group.size());
                    return summary;
                })
                .sorted(Comparator.comparing(CategorySummary::getTotal).reversed())
                .collect(Collectors.toList());
    }

    public DashboardResponse getDashboard() {
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();

        List<Expense> allExpenses = expenseRepository.findAll();
        List<Expense> monthlyExpenses = filterByMonth(year, month);

        BigDecimal currentMonthTotal = sum(monthlyExpenses);
        BigDecimal overallTotal = sum(allExpenses);

        String topCategory = null;
        BigDecimal topCategoryTotal = BigDecimal.ZERO;

        Map<String, BigDecimal> byCategory = monthlyExpenses.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getCategoryName() != null ? e.getCategoryName() : "Unknown",
                        Collectors.reducing(BigDecimal.ZERO, Expense::getAmount, BigDecimal::add)
                ));

        for (Map.Entry<String, BigDecimal> entry : byCategory.entrySet()) {
            if (entry.getValue().compareTo(topCategoryTotal) > 0) {
                topCategory = entry.getKey();
                topCategoryTotal = entry.getValue();
            }
        }

        return new DashboardResponse(currentMonthTotal, monthlyExpenses.size(),
                topCategory, topCategoryTotal, overallTotal, month, year);
    }

    private List<Expense> filterByMonth(int year, int month) {
        return expenseRepository.findAll().stream()
                .filter(e -> e.getExpenseDate().getYear() == year
                        && e.getExpenseDate().getMonthValue() == month)
                .collect(Collectors.toList());
    }

    private BigDecimal sum(List<Expense> expenses) {
        return expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private Category resolveActiveCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + categoryId));
        if (!category.isActive()) {
            throw new BusinessException("Category is not active: " + category.getName());
        }
        return category;
    }

    private Expense buildExpense(Expense expense, ExpenseRequest request, Category category) {
        expense.setTitle(request.getTitle());
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setCategoryId(category.getId());
        expense.setCategoryName(category.getName());
        expense.setPaymentMethod(request.getPaymentMethod());
        expense.setNotes(request.getNotes());
        return expense;
    }
}
