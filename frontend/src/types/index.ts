export interface Account {
  id: number;
  sortcode: string;
  accountNumber: string;
  customerNumber: string;
  accountType: string;
  interestRate: number;
  openedDate: string;
  overdraftLimit: number;
  lastStmtDate: string | null;
  nextStmtDate: string | null;
  availableBalance: number;
  actualBalance: number;
}

export interface Customer {
  id: number;
  sortcode: string;
  customerNumber: string;
  name: string;
  address: string | null;
  dateOfBirth: string | null;
  creditScore: number | null;
  csReviewDate: string | null;
}

export interface Transaction {
  id: number;
  sortcode: string;
  transactionNumber: string;
  transactionDate: string;
  transactionTime: string;
  referenceNumber: string | null;
  transactionType: string;
  description: string | null;
  amount: number;
}

export interface ApiResponse<T> {
  success: boolean;
  data: T;
  message: string | null;
}

export interface AccountCreateRequest {
  sortcode: string;
  accountNumber: string;
  customerNumber: string;
  accountType: string;
  interestRate?: number;
  overdraftLimit?: number;
}

export interface CustomerCreateRequest {
  sortcode: string;
  customerNumber: string;
  name: string;
  address?: string;
  dateOfBirth?: string;
}

export interface DebitCreditRequest {
  sortcode: string;
  accountNumber: string;
  amount: number;
  type: 'CR' | 'DR';
  description?: string;
}

export interface TransferRequest {
  fromSortcode: string;
  fromAccountNumber: string;
  toSortcode: string;
  toAccountNumber: string;
  amount: number;
  description?: string;
}
