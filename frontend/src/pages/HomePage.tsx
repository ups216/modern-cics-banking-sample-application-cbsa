import React from 'react';
import { Typography, Card } from 'antd';

const { Title, Paragraph } = Typography;

export const HomePage: React.FC = () => {
  // TODO: migrate from BMS BNK1MAI — main menu screen
  return (
    <div>
      <Title>Modern Banking System</Title>
      <Card>
        <Paragraph>
          Placeholder — will be migrated from BMS BNK1MAI mapset (Main Menu).
        </Paragraph>
        <Paragraph>
          Use the navigation menu to access banking functions.
        </Paragraph>
      </Card>
    </div>
  );
};
