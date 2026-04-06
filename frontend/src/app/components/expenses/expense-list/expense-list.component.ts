import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormBuilder, FormGroup } from '@angular/forms';
import { ExpenseService } from '../../../services/expense.service';
import { CategoryService } from '../../../services/category.service';
import { Expense } from '../../../models/expense.model';
import { Category } from '../../../models/category.model';

@Component({
  selector: 'app-expense-list',
  standalone: true,
  imports: [CommonModule, RouterLink, ReactiveFormsModule],
  templateUrl: './expense-list.component.html'
})
export class ExpenseListComponent implements OnInit {

  expenses: Expense[] = [];
  categories: Category[] = [];
  filterForm: FormGroup;
  error: string | null = null;
  success: string | null = null;

  constructor(
    private expenseService: ExpenseService,
    private categoryService: CategoryService,
    private fb: FormBuilder
  ) {
    const now = new Date();
    this.filterForm = this.fb.group({
      year: [now.getFullYear()],
      month: [now.getMonth() + 1],
      categoryId: [null]
    });
  }

  ngOnInit(): void {
    this.categoryService.getAll().subscribe(cats => this.categories = cats);
    this.loadExpenses();
  }

  loadExpenses(): void {
    const { year, month, categoryId } = this.filterForm.value;
    this.expenseService.getAll({ year, month, categoryId: categoryId || undefined }).subscribe({
      next: data => this.expenses = data,
      error: () => this.error = 'Failed to load expenses'
    });
  }

  applyFilters(): void {
    this.loadExpenses();
  }

  clearFilters(): void {
    const now = new Date();
    this.filterForm.setValue({ year: now.getFullYear(), month: now.getMonth() + 1, categoryId: null });
    this.loadExpenses();
  }

  delete(expense: Expense): void {
    if (!confirm(`Delete "${expense.title}"?`)) return;
    this.expenseService.delete(expense.id).subscribe({
      next: () => {
        this.success = 'Expense deleted';
        this.loadExpenses();
        setTimeout(() => this.success = null, 3000);
      },
      error: () => this.error = 'Failed to delete expense'
    });
  }

  get total(): number {
    return this.expenses.reduce((sum, e) => sum + e.amount, 0);
  }

  monthOptions = [
    { value: 1, label: 'January' }, { value: 2, label: 'February' },
    { value: 3, label: 'March' }, { value: 4, label: 'April' },
    { value: 5, label: 'May' }, { value: 6, label: 'June' },
    { value: 7, label: 'July' }, { value: 8, label: 'August' },
    { value: 9, label: 'September' }, { value: 10, label: 'October' },
    { value: 11, label: 'November' }, { value: 12, label: 'December' }
  ];
}
