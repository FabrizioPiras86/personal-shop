import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { CategoryService } from '../../../services/category.service';
import { Category } from '../../../models/category.model';

@Component({
  selector: 'app-category-list',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './category-list.component.html'
})
export class CategoryListComponent implements OnInit {

  categories: Category[] = [];
  error: string | null = null;
  success: string | null = null;

  constructor(private categoryService: CategoryService) {}

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.categoryService.getAll().subscribe({
      next: data => this.categories = data,
      error: () => this.error = 'Failed to load categories'
    });
  }

  delete(category: Category): void {
    if (!confirm(`Delete "${category.name}"?`)) return;
    this.categoryService.delete(category.id).subscribe({
      next: () => {
        this.success = 'Category deleted';
        this.load();
        setTimeout(() => this.success = null, 3000);
      },
      error: err => {
        this.error = err.error?.error || 'Failed to delete category';
      }
    });
  }
}
