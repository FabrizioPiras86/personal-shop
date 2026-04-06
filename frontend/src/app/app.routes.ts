import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  {
    path: 'dashboard',
    loadComponent: () => import('./components/dashboard/dashboard.component').then(m => m.DashboardComponent)
  },
  {
    path: 'expenses',
    loadComponent: () => import('./components/expenses/expense-list/expense-list.component').then(m => m.ExpenseListComponent)
  },
  {
    path: 'expenses/new',
    loadComponent: () => import('./components/expenses/expense-form/expense-form.component').then(m => m.ExpenseFormComponent)
  },
  {
    path: 'expenses/:id/edit',
    loadComponent: () => import('./components/expenses/expense-form/expense-form.component').then(m => m.ExpenseFormComponent)
  },
  {
    path: 'categories',
    loadComponent: () => import('./components/categories/category-list/category-list.component').then(m => m.CategoryListComponent)
  },
  {
    path: 'categories/new',
    loadComponent: () => import('./components/categories/category-form/category-form.component').then(m => m.CategoryFormComponent)
  },
  {
    path: 'categories/:id/edit',
    loadComponent: () => import('./components/categories/category-form/category-form.component').then(m => m.CategoryFormComponent)
  }
];
