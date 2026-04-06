export interface Expense {
  id: number;
  title: string;
  description?: string;
  amount: number;
  expenseDate: string;
  categoryId: number;
  categoryName?: string;
  paymentMethod?: string;
  notes?: string;
}

export interface ExpenseRequest {
  title: string;
  description?: string;
  amount: number;
  expenseDate: string;
  categoryId: number;
  paymentMethod?: string;
  notes?: string;
}

export interface DashboardData {
  currentMonthTotal: number;
  currentMonthCount: number;
  topCategory: string | null;
  topCategoryTotal: number;
  overallTotal: number;
  currentMonth: number;
  currentYear: number;
}

export interface MonthlySummary {
  year: number;
  month: number;
  total: number;
  count: number;
}
