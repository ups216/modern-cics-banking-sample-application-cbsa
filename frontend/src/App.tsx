import React from 'react';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import { ConfigProvider } from 'antd';
import { Layout } from './components/Layout';
import { HomePage } from './pages/HomePage';
import { AccountMenuPage } from './pages/AccountMenuPage';
import { CreateAccountPage } from './pages/CreateAccountPage';
import { UpdateAccountPage } from './pages/UpdateAccountPage';
import { DeleteAccountPage } from './pages/DeleteAccountPage';
import { CreateCustomerPage } from './pages/CreateCustomerPage';
import { DeleteCustomerPage } from './pages/DeleteCustomerPage';
import { TransferPage } from './pages/TransferPage';

const App: React.FC = () => {
  return (
    <ConfigProvider>
      <BrowserRouter>
        <Routes>
          <Route element={<Layout />}>
            <Route path="/" element={<HomePage />} />
            <Route path="/accounts" element={<AccountMenuPage />} />
            <Route path="/accounts/create" element={<CreateAccountPage />} />
            <Route path="/accounts/update" element={<UpdateAccountPage />} />
            <Route path="/accounts/delete" element={<DeleteAccountPage />} />
            <Route path="/customers/create" element={<CreateCustomerPage />} />
            <Route path="/customers/delete" element={<DeleteCustomerPage />} />
            <Route path="/transactions/transfer" element={<TransferPage />} />
          </Route>
        </Routes>
      </BrowserRouter>
    </ConfigProvider>
  );
};

export default App;
