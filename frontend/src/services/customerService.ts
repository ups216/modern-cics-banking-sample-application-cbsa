import api from './api';
import type { Customer, CustomerCreateRequest, ApiResponse } from '../types';

export const customerService = {
  list: () =>
    api.get<ApiResponse<Customer[]>>('/customers'),

  get: (sortcode: string, customerNumber: string) =>
    api.get<ApiResponse<Customer>>(`/customers/${sortcode}/${customerNumber}`),

  create: (data: CustomerCreateRequest) =>
    api.post<ApiResponse<Customer>>('/customers', data),

  update: (sortcode: string, customerNumber: string, data: Partial<Customer>) =>
    api.put<ApiResponse<Customer>>(`/customers/${sortcode}/${customerNumber}`, data),

  delete: (sortcode: string, customerNumber: string) =>
    api.delete(`/customers/${sortcode}/${customerNumber}`),

  calculateCreditScore: (sortcode: string, customerNumber: string) =>
    api.post<ApiResponse<Customer>>(`/customers/${sortcode}/${customerNumber}/credit-score`),
};
