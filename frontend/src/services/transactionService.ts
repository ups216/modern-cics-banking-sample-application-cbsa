import api from './api';
import type { Transaction, DebitCreditRequest, TransferRequest, ApiResponse } from '../types';

export const transactionService = {
  list: () =>
    api.get<ApiResponse<Transaction[]>>('/transactions'),

  get: (sortcode: string, transactionNumber: string) =>
    api.get<ApiResponse<Transaction>>(`/transactions/${sortcode}/${transactionNumber}`),

  debitCredit: (data: DebitCreditRequest) =>
    api.post<ApiResponse<Transaction>>('/transactions/debit-credit', data),

  transfer: (data: TransferRequest) =>
    api.post<ApiResponse<Transaction>>('/transactions/transfer', data),
};
