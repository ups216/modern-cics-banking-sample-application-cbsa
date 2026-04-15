import api from './api';
import type { Account, AccountCreateRequest, ApiResponse } from '../types';

export const accountService = {
  list: () =>
    api.get<ApiResponse<Account[]>>('/accounts'),

  get: (sortcode: string, accountNumber: string) =>
    api.get<ApiResponse<Account>>(`/accounts/${sortcode}/${accountNumber}`),

  getByCustomer: (customerNumber: string) =>
    api.get<ApiResponse<Account[]>>(`/accounts/customer/${customerNumber}`),

  create: (data: AccountCreateRequest) =>
    api.post<ApiResponse<Account>>('/accounts', data),

  update: (sortcode: string, accountNumber: string, data: Partial<Account>) =>
    api.put<ApiResponse<Account>>(`/accounts/${sortcode}/${accountNumber}`, data),

  delete: (sortcode: string, accountNumber: string) =>
    api.delete(`/accounts/${sortcode}/${accountNumber}`),
};
