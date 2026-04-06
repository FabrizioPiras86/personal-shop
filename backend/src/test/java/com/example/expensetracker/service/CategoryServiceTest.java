package com.example.expensetracker.service;

import com.example.expensetracker.dto.CategoryRequest;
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

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private ExpenseRepository expenseRepository;

    @InjectMocks
    private CategoryService categoryService;

    private Category sampleCategory;

    @BeforeEach
    void setUp() {
        sampleCategory = new Category(1L, "Trasporti", "Mezzi pubblici", "#2196F3", true);
    }

    @Test
    void findById_existingCategory_returnsCategory() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(sampleCategory));

        Category result = categoryService.findById(1L);

        assertThat(result.getName()).isEqualTo("Trasporti");
    }

    @Test
    void findById_missingCategory_throwsException() {
        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> categoryService.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void create_validRequest_savesCategory() {
        CategoryRequest request = new CategoryRequest();
        request.setName("Salute");
        request.setColor("#F44336");

        when(categoryRepository.save(any())).thenAnswer(inv -> {
            Category c = inv.getArgument(0);
            c.setId(2L);
            return c;
        });

        Category result = categoryService.create(request);

        assertThat(result.getName()).isEqualTo("Salute");
        assertThat(result.isActive()).isTrue();
        verify(categoryRepository).save(any(Category.class));
    }

    @Test
    void delete_categoryWithExpenses_throwsException() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(sampleCategory));
        when(expenseRepository.findByCategoryId(1L)).thenReturn(List.of(new Expense()));

        assertThatThrownBy(() -> categoryService.delete(1L))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("expenses associated");
    }

    @Test
    void delete_categoryWithoutExpenses_deletesSuccessfully() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(sampleCategory));
        when(expenseRepository.findByCategoryId(1L)).thenReturn(List.of());

        categoryService.delete(1L);

        verify(categoryRepository).deleteById(1L);
    }
}
