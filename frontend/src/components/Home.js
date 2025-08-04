import React, { useState, useEffect } from 'react';
import { Card, Row, Col, Badge } from 'react-bootstrap';
import axios from 'axios';

function Home() {
  const [stats, setStats] = useState({
    products: 0,
    users: 0,
    orders: 0,
    revenue: 0
  });

  useEffect(() => {
    fetchStats();
  }, []);

  const fetchStats = async () => {
    try {
      // 获取商品数量
      const productsResponse = await axios.get('/api/products');
      const productsCount = productsResponse.data.length;

      // 获取用户数量
      const usersResponse = await axios.get('/api/users');
      const usersCount = usersResponse.data.length;

      // 获取订单数量
      const ordersResponse = await axios.get('/api/orders');
      const ordersCount = ordersResponse.data.length;

      // 计算总收入
      const totalRevenue = ordersResponse.data.reduce((sum, order) => {
        return sum + (order.totalAmount || 0);
      }, 0);

      setStats({
        products: productsCount,
        users: usersCount,
        orders: ordersCount,
        revenue: totalRevenue
      });
    } catch (error) {
      console.error('Error fetching stats:', error);
    }
  };

  return (
    <div>
      <h1 className="mb-4">E-Commerce Dashboard</h1>
      
      <Row>
        <Col md={3}>
          <Card className="text-center mb-3">
            <Card.Body>
              <Card.Title>Products</Card.Title>
              <h2 className="text-primary">{stats.products}</h2>
              <Badge bg="info">Total Products</Badge>
            </Card.Body>
          </Card>
        </Col>
        
        <Col md={3}>
          <Card className="text-center mb-3">
            <Card.Body>
              <Card.Title>Users</Card.Title>
              <h2 className="text-success">{stats.users}</h2>
              <Badge bg="success">Registered Users</Badge>
            </Card.Body>
          </Card>
        </Col>
        
        <Col md={3}>
          <Card className="text-center mb-3">
            <Card.Body>
              <Card.Title>Orders</Card.Title>
              <h2 className="text-warning">{stats.orders}</h2>
              <Badge bg="warning">Total Orders</Badge>
            </Card.Body>
          </Card>
        </Col>
        
        <Col md={3}>
          <Card className="text-center mb-3">
            <Card.Body>
              <Card.Title>Revenue</Card.Title>
              <h2 className="text-danger">${stats.revenue.toFixed(2)}</h2>
              <Badge bg="danger">Total Revenue</Badge>
            </Card.Body>
          </Card>
        </Col>
      </Row>

      <Row>
        <Col md={6}>
          <Card>
            <Card.Header>
              <h5>Quick Actions</h5>
            </Card.Header>
            <Card.Body>
              <div className="d-grid gap-2">
                <a href="/products" className="btn btn-primary">Manage Products</a>
                <a href="/users" className="btn btn-success">Manage Users</a>
                <a href="/orders" className="btn btn-warning">View Orders</a>
              </div>
            </Card.Body>
          </Card>
        </Col>
        
        <Col md={6}>
          <Card>
            <Card.Header>
              <h5>System Status</h5>
            </Card.Header>
            <Card.Body>
              <div className="d-flex justify-content-between align-items-center mb-2">
                <span>API Gateway</span>
                <Badge bg="success">Online</Badge>
              </div>
              <div className="d-flex justify-content-between align-items-center mb-2">
                <span>Database</span>
                <Badge bg="success">Connected</Badge>
              </div>
              <div className="d-flex justify-content-between align-items-center mb-2">
                <span>Message Queue</span>
                <Badge bg="success">Active</Badge>
              </div>
            </Card.Body>
          </Card>
        </Col>
      </Row>
    </div>
  );
}

export default Home; 