import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, ActivatedRoute, Router } from '@angular/router';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CategoryService } from '../../../services/category.service';

@Component({
  selector: 'app-category-form',
  standalone: true,
  imports: [CommonModule, RouterLink, ReactiveFormsModule],
  templateUrl: './category-form.component.html'
})
export class CategoryFormComponent implements OnInit {

  form: FormGroup;
  editId: number | null = null;
  error: string | null = null;
  submitting = false;

  constructor(
    private fb: FormBuilder,
    private categoryService: CategoryService,
    private route: ActivatedRoute,
    private router: Router
  ) {
    this.form = this.fb.group({
      name: ['', Validators.required],
      description: [''],
      color: ['#6c757d'],
      active: [true]
    });
  }

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.editId = +id;
      this.categoryService.getById(this.editId).subscribe({
        next: cat => this.form.patchValue(cat),
        error: () => this.error = 'Category not found'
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
      ? this.categoryService.update(this.editId, request)
      : this.categoryService.create(request);

    op.subscribe({
      next: () => this.router.navigate(['/categories']),
      error: err => {
        this.error = err.error?.error || 'Failed to save category';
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
