import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Expense, ExpenseRequest, DashboardData, MonthlySummary } from '../models/expense.model';
import { CategorySummary } from '../models/category.model';
import { environment } from '../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ExpenseService {

  private base = `${environment.apiUrl}/expenses`;

  constructor(private http: HttpClient) {}

  getAll(filters?: { year?: number; month?: number; categoryId?: number; startDate?: string; endDate?: string }): Observable<Expense[]> {
    let params = new HttpParams();
    if (filters?.year) params = params.set('year', filters.year);
    if (filters?.month) params = params.set('month', filters.month);
    if (filters?.categoryId) params = params.set('categoryId', filters.categoryId);
    if (filters?.startDate) params = params.set('startDate', filters.startDate);
    if (filters?.endDate) params = params.set('endDate', filters.endDate);
    return this.http.get<Expense[]>(this.base, { params });
  }

  getById(id: number): Observable<Expense> {
    return this.http.get<Expense>(`${this.base}/${id}`);
  }

  create(request: ExpenseRequest): Observable<Expense> {
    return this.http.post<Expense>(this.base, request);
  }

  update(id: number, request: ExpenseRequest): Observable<Expense> {
    return this.http.put<Expense>(`${this.base}/${id}`, request);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/${id}`);
  }

  getDashboard(): Observable<DashboardData> {
    return this.http.get<DashboardData>(`${environment.apiUrl}/dashboard`);
  }

  getMonthlySummary(year: number, month: number): Observable<MonthlySummary> {
    return this.http.get<MonthlySummary>(`${this.base}/summary/monthly`, {
      params: { year, month }
    });
  }

  getCategorySummary(year: number, month: number): Observable<CategorySummary[]> {
    return this.http.get<CategorySummary[]>(`${this.base}/summary/by-category`, {
      params: { year, month }
    });
  }
}
