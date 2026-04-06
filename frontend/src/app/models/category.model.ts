export interface Category {
  id: number;
  name: string;
  description?: string;
  color?: string;
  active: boolean;
}

export interface CategoryRequest {
  name: string;
  description?: string;
  color?: string;
  active?: boolean;
}

export interface CategorySummary {
  categoryId: number;
  categoryName: string;
  color?: string;
  total: number;
  count: number;
}
