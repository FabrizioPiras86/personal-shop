import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, ActivatedRoute, Router } from '@angular/router';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ExpenseService } from '../../../services/expense.service';
import { CategoryService } from '../../../services/category.service';
import { Category } from '../../../models/category.model';

@Component({
  selector: 'app-expense-form',
  standalone: true,
  imports: [CommonModule, RouterLink, ReactiveFormsModule],
  templateUrl: './expense-form.component.html'
})
export class ExpenseFormComponent implements OnInit {

  form: FormGroup;
  categories: Category[] = [];
  editId: number | null = null;
  error: string | null = null;
  submitting = false;

  constructor(
    private fb: FormBuilder,
    private expenseService: ExpenseService,
    private categoryService: CategoryService,
    private route: ActivatedRoute,
    private router: Router
  ) {
    this.form = this.fb.group({
      title: ['', Validators.required],
      description: [''],
      amount: [null, [Validators.required, Validators.min(0.01)]],
      expenseDate: ['', Validators.required],
      categoryId: [null, Validators.required],
      paymentMethod: [''],
      notes: ['']
    });
  }

  ngOnInit(): void {
    this.categoryService.getAll().subscribe(cats => {
      this.categories = cats.filter(c => c.active);
    });

    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.editId = +id;
      this.expenseService.getById(this.editId).subscribe({
        next: expense => {
          this.form.patchValue({
            title: expense.title,
            description: expense.description,
            amount: expense.amount,
            expenseDate: expense.expenseDate,
            categoryId: expense.categoryId,
            paymentMethod: expense.paymentMethod,
            notes: expense.notes
          });
        },
        error: () => this.error = 'Expense not found'
      });
    }
  }

  submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.submitting = true;
    const request = this.form.value;

    const op = this.editId
      ? this.expenseService.update(this.editId, request)
      : this.expenseService.create(request);

    op.subscribe({
      next: () => this.router.navigate(['/expenses']),
      error: err => {
        this.error = err.error?.error || 'Failed to save expense';
        this.submitting = false;
      }
    });
  }

  isInvalid(field: string): boolean {
    const control = this.form.get(field);
    return !!(control?.invalid && control?.touched);
  }

  get isEdit(): boolean {
    return this.editId !== null;
  }
}
