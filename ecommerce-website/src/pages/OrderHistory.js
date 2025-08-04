import React from 'react';
import { Container, Row, Col, Card, Badge, Button } from 'react-bootstrap';
import { FaEye } from 'react-icons/fa';

function OrderHistory() {
  const orders = [
    {
      id: 'ORD-001',
      date: '2024-01-15',
      total: 299.97,
      status: 'Delivered',
      items: 3
    },
    {
      id: 'ORD-002',
      date: '2024-01-10',
      total: 129.99,
      status: 'Shipped',
      items: 1
    },
    {
      id: 'ORD-003',
      date: '2024-01-05',
      total: 89.99,
      status: 'Processing',
      items: 2
    }
  ];

  const getStatusBadge = (status) => {
    switch (status) {
      case 'Delivered':
        return <Badge bg="success">{status}</Badge>;
      case 'Shipped':
        return <Badge bg="info">{status}</Badge>;
      case 'Processing':
        return <Badge bg="warning">{status}</Badge>;
      default:
        return <Badge bg="secondary">{status}</Badge>;
    }
  };

  return (
    <Container className="py-5">
      <h1 className="mb-4">Order History</h1>
      
      {orders.length === 0 ? (
        <Card>
          <Card.Body className="text-center py-5">
            <h4>No orders yet</h4>
            <p className="text-muted">Start shopping to see your order history</p>
            <Button variant="primary">Start Shopping</Button>
          </Card.Body>
        </Card>
      ) : (
        <Row>
          {orders.map((order) => (
            <Col key={order.id} lg={6} className="mb-3">
              <Card>
                <Card.Body>
                  <Row className="align-items-center">
                    <Col>
                      <h6 className="mb-1">Order #{order.id}</h6>
                      <p className="text-muted mb-1">
                        {new Date(order.date).toLocaleDateString()}
                      </p>
                      <p className="text-muted mb-0">
                        {order.items} item{order.items !== 1 ? 's' : ''}
                      </p>
                    </Col>
                    <Col xs="auto">
                      <div className="text-end">
                        <div className="mb-2">
                          {getStatusBadge(order.status)}
                        </div>
                        <h6 className="mb-1">${order.total}</h6>
                        <Button variant="outline-primary" size="sm">
                          <FaEye className="me-1" />
                          View Details
                        </Button>
                      </div>
                    </Col>
                  </Row>
                </Card.Body>
              </Card>
            </Col>
          ))}
        </Row>
      )}
    </Container>
  );
}

export default OrderHistory; 