import React from 'react';
import { Layout as AntLayout, Menu } from 'antd';
import { Outlet, useNavigate, useLocation } from 'react-router-dom';

const { Header, Content, Footer } = AntLayout;

const menuItems = [
  { key: '/', label: 'Home' },
  { key: '/accounts', label: 'Accounts' },
  { key: '/accounts/create', label: 'Create Account' },
  { key: '/accounts/update', label: 'Update Account' },
  { key: '/accounts/delete', label: 'Delete Account' },
  { key: '/customers/create', label: 'Create Customer' },
  { key: '/customers/delete', label: 'Delete Customer' },
  { key: '/transactions/transfer', label: 'Transfer' },
];

export const Layout: React.FC = () => {
  const navigate = useNavigate();
  const location = useLocation();

  return (
    <AntLayout style={{ minHeight: '100vh' }}>
      <Header>
        <div style={{ color: 'white', fontSize: 18, fontWeight: 'bold', float: 'left', marginRight: 40 }}>
          Modern Banking
        </div>
        <Menu
          theme="dark"
          mode="horizontal"
          selectedKeys={[location.pathname]}
          items={menuItems}
          onClick={({ key }) => navigate(key)}
          style={{ flex: 1, minWidth: 0 }}
        />
      </Header>
      <Content style={{ padding: '24px', maxWidth: 1200, margin: '0 auto', width: '100%' }}>
        <Outlet />
      </Content>
      <Footer style={{ textAlign: 'center' }}>
        Modern Banking — Migrated from CBSA Mainframe
      </Footer>
    </AntLayout>
  );
};
