import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { Navbar, Nav, Container, Form, Button, Badge } from 'react-bootstrap';
import { FaShoppingCart, FaUser, FaSearch } from 'react-icons/fa';
import { useAuth } from '../context/AuthContext';
import { useCart } from '../context/CartContext';

function Header() {
  const { user, logout } = useAuth();
  const { cartItems } = useCart();
  const navigate = useNavigate();

  const cartItemCount = cartItems.reduce((total, item) => total + item.quantity, 0);

  const handleLogout = () => {
    logout();
    navigate('/');
  };

  return (
    <Navbar bg="white" expand="lg" className="header shadow-sm">
      <Container>
        <Navbar.Brand as={Link} to="/" className="navbar-brand">
          <i className="fas fa-shopping-bag me-2"></i>
          ShopHub
        </Navbar.Brand>
        
        <Navbar.Toggle aria-controls="basic-navbar-nav" />
        <Navbar.Collapse id="basic-navbar-nav">
          <Nav className="me-auto">
            <Nav.Link as={Link} to="/" className="nav-link">
              Home
            </Nav.Link>
            <Nav.Link as={Link} to="/products" className="nav-link">
              Products
            </Nav.Link>
            <Nav.Link href="#categories" className="nav-link">
              Categories
            </Nav.Link>
            <Nav.Link href="#about" className="nav-link">
              About
            </Nav.Link>
          </Nav>

          {/* Search Bar */}
          <Form className="d-flex me-3">
            <Form.Control
              type="search"
              placeholder="Search products..."
              className="me-2"
              aria-label="Search"
            />
            <Button variant="outline-primary">
              <FaSearch />
            </Button>
          </Form>

          {/* User Menu */}
          <Nav className="ms-auto">
            <Nav.Link as={Link} to="/cart" className="position-relative me-3">
              <FaShoppingCart size={20} />
              {cartItemCount > 0 && (
                <Badge 
                  bg="danger" 
                  className="cart-badge"
                >
                  {cartItemCount}
                </Badge>
              )}
            </Nav.Link>

            {user ? (
              <Nav className="d-flex align-items-center">
                <Nav.Link as={Link} to="/profile" className="nav-link">
                  <FaUser className="me-1" />
                  {user.firstName || 'Profile'}
                </Nav.Link>
                <Nav.Link as={Link} to="/orders" className="nav-link">
                  Orders
                </Nav.Link>
                <Button 
                  variant="outline-primary" 
                  size="sm"
                  onClick={handleLogout}
                >
                  Logout
                </Button>
              </Nav>
            ) : (
              <Nav>
                <Nav.Link as={Link} to="/login" className="nav-link">
                  Login
                </Nav.Link>
                <Nav.Link as={Link} to="/register">
                  <Button variant="primary" size="sm">
                    Sign Up
                  </Button>
                </Nav.Link>
              </Nav>
            )}
          </Nav>
        </Navbar.Collapse>
      </Container>
    </Navbar>
  );
}

export default Header; 