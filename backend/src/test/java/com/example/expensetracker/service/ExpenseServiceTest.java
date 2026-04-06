package com.example.expensetracker.service;

import com.example.expensetracker.dto.DashboardResponse;
import com.example.expensetracker.dto.ExpenseRequest;
import com.example.expensetracker.exception.BusinessException;
import com.example.expensetracker.exception.ResourceNotFoundException;
import com.example.expensetracker.model.Category;
import com.example.expensetracker.model.Expense;
import com.example.expensetracker.repository.CategoryRepository;
import com.example.expensetracker.repository.ExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ExpenseService expenseService;

    private Category activeCategory;
    private Category inactiveCategory;

    @BeforeEach
    void setUp() {
        activeCategory = new Category(1L, "Spesa alimentare", null, "#4CAF50", true);
        inactiveCategory = new Category(2L, "Archiviata", null, null, false);
    }

    @Test
    void create_withActiveCategory_savesExpense() {
        ExpenseRequest request = buildRequest(new BigDecimal("50.00"), 1L);
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(activeCategory));
        when(expenseRepository.save(any())).thenAnswer(inv -> {
            Expense e = inv.getArgument(0);
            e.setId(1L);
            return e;
        });

        Expense result = expenseService.create(request);

        assertThat(result.getCategoryName()).isEqualTo("Spesa alimentare");
        assertThat(result.getAmount()).isEqualByComparingTo("50.00");
    }

    @Test
    void create_withInactiveCategory_throwsException() {
        ExpenseRequest request = buildRequest(new BigDecimal("30.00"), 2L);
        when(categoryRepository.findById(2L)).thenReturn(Optional.of(inactiveCategory));

        assertThatThrownBy(() -> expenseService.create(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("not active");
    }

    @Test
    void create_withMissingCategory_throwsException() {
        ExpenseRequest request = buildRequest(new BigDecimal("30.00"), 99L);
        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> expenseService.create(request))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_existingExpense_deletesSuccessfully() {
        Expense expense = new Expense();
        expense.setId(1L);
        when(expenseRepository.findById(1L)).thenReturn(Optional.of(expense));

        expenseService.delete(1L);

        verify(expenseRepository).deleteById(1L);
    }

    @Test
    void getDashboard_returnsCurrentMonthSummary() {
        LocalDate now = LocalDate.now();
        Expense e1 = expense(new BigDecimal("100.00"), now, 1L, "Spesa alimentare");
        Expense e2 = expense(new BigDecimal("50.00"), now, 1L, "Spesa alimentare");
        Expense e3 = expense(new BigDecimal("200.00"), now.minusMonths(1), 1L, "Spesa alimentare");

        when(expenseRepository.findAll()).thenReturn(List.of(e1, e2, e3));

        DashboardResponse dashboard = expenseService.getDashboard();

        assertThat(dashboard.getCurrentMonthTotal()).isEqualByComparingTo("150.00");
        assertThat(dashboard.getCurrentMonthCount()).isEqualTo(2);
        assertThat(dashboard.getOverallTotal()).isEqualByComparingTo("350.00");
        assertThat(dashboard.getTopCategory()).isEqualTo("Spesa alimentare");
    }

    private ExpenseRequest buildRequest(BigDecimal amount, Long categoryId) {
        ExpenseRequest req = new ExpenseRequest();
        req.setTitle("Test expense");
        req.setAmount(amount);
        req.setExpenseDate(LocalDate.now());
        req.setCategoryId(categoryId);
        return req;
    }

    private Expense expense(BigDecimal amount, LocalDate date, Long categoryId, String categoryName) {
        Expense e = new Expense();
        e.setAmount(amount);
        e.setExpenseDate(date);
        e.setCategoryId(categoryId);
        e.setCategoryName(categoryName);
        return e;
    }
}
