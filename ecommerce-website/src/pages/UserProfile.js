import React from 'react';
import { Container, Row, Col, Card, Form, Button } from 'react-bootstrap';

function UserProfile() {
  return (
    <Container className="py-5">
      <h1 className="mb-4">My Profile</h1>
      <Row>
        <Col lg={8}>
          <Card>
            <Card.Header>
              <h5>Personal Information</h5>
            </Card.Header>
            <Card.Body>
              <Row>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>First Name</Form.Label>
                    <Form.Control type="text" defaultValue="John" />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>Last Name</Form.Label>
                    <Form.Control type="text" defaultValue="Doe" />
                  </Form.Group>
                </Col>
              </Row>
              <Form.Group className="mb-3">
                <Form.Label>Email</Form.Label>
                <Form.Control type="email" defaultValue="john.doe@example.com" />
              </Form.Group>
              <Form.Group className="mb-3">
                <Form.Label>Phone</Form.Label>
                <Form.Control type="tel" defaultValue="+1-555-0101" />
              </Form.Group>
              <Button variant="primary">Update Profile</Button>
            </Card.Body>
          </Card>
        </Col>

        <Col lg={4}>
          <Card>
            <Card.Header>
              <h5>Account Settings</h5>
            </Card.Header>
            <Card.Body>
              <Button variant="outline-primary" className="w-100 mb-2">
                Change Password
              </Button>
              <Button variant="outline-secondary" className="w-100 mb-2">
                Notification Settings
              </Button>
              <Button variant="outline-danger" className="w-100">
                Delete Account
              </Button>
            </Card.Body>
          </Card>
        </Col>
      </Row>
    </Container>
  );
}

export default UserProfile; 