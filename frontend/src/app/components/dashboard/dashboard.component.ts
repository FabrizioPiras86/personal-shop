import { Component, OnInit, OnDestroy, ElementRef, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ExpenseService } from '../../services/expense.service';
import { DashboardData } from '../../models/expense.model';
import { CategorySummary } from '../../models/category.model';
import { Chart, registerables } from 'chart.js';

Chart.register(...registerables);

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard.component.html'
})
export class DashboardComponent implements OnInit, OnDestroy {

  @ViewChild('chartCanvas') chartCanvas!: ElementRef<HTMLCanvasElement>;

  dashboard: DashboardData | null = null;
  categorySummaries: CategorySummary[] = [];
  error: string | null = null;
  private chart: Chart | null = null;

  constructor(private expenseService: ExpenseService) {}

  ngOnInit(): void {
    this.expenseService.getDashboard().subscribe({
      next: data => {
        this.dashboard = data;
        this.loadCategorySummary(data.currentYear, data.currentMonth);
      },
      error: () => this.error = 'Failed to load dashboard data'
    });
  }

  private loadCategorySummary(year: number, month: number): void {
    this.expenseService.getCategorySummary(year, month).subscribe({
      next: summaries => {
        this.categorySummaries = summaries;
        // defer so Angular renders the *ngIf canvas before we access it
        setTimeout(() => this.renderChart(), 0);
      }
    });
  }

  private renderChart(): void {
    if (!this.chartCanvas || this.categorySummaries.length === 0) return;

    if (this.chart) {
      this.chart.destroy();
    }

    const labels = this.categorySummaries.map(s => s.categoryName);
    const data = this.categorySummaries.map(s => s.total);
    const colors = this.categorySummaries.map(s => s.color || '#6c757d');

    this.chart = new Chart(this.chartCanvas.nativeElement, {
      type: 'bar',
      data: {
        labels,
        datasets: [{
          label: 'Total (€)',
          data,
          backgroundColor: colors.map(c => c + 'cc'),
          borderColor: colors,
          borderWidth: 1
        }]
      },
      options: {
        responsive: true,
        plugins: {
          legend: { display: false }
        },
        scales: {
          y: {
            beginAtZero: true,
            ticks: {
              callback: value => '€' + value
            }
          }
        }
      }
    });
  }

  ngOnDestroy(): void {
    if (this.chart) {
      this.chart.destroy();
    }
  }

  monthName(month: number): string {
    return new Date(2000, month - 1, 1).toLocaleString('en', { month: 'long' });
  }
}
