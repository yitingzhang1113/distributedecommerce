import React from 'react';
import { Container, Row, Col } from 'react-bootstrap';
import { Link } from 'react-router-dom';
import { FaFacebook, FaTwitter, FaInstagram, FaLinkedin } from 'react-icons/fa';

function Footer() {
  return (
    <footer className="footer">
      <Container>
        <Row>
          <Col md={4} className="mb-4">
            <h5>ShopHub</h5>
            <p className="text-muted">
              Your one-stop destination for all your shopping needs. 
              Quality products, great prices, and excellent service.
            </p>
            <div className="d-flex gap-3">
              <a href="https://facebook.com" target="_blank" rel="noopener noreferrer" className="text-light">
                <FaFacebook size={20} />
              </a>
              <a href="https://twitter.com" target="_blank" rel="noopener noreferrer" className="text-light">
                <FaTwitter size={20} />
              </a>
              <a href="https://instagram.com" target="_blank" rel="noopener noreferrer" className="text-light">
                <FaInstagram size={20} />
              </a>
              <a href="https://linkedin.com" target="_blank" rel="noopener noreferrer" className="text-light">
                <FaLinkedin size={20} />
              </a>
            </div>
          </Col>
          
          <Col md={2} className="mb-4">
            <h5>Shop</h5>
            <ul className="list-unstyled">
              <li><Link to="/products">All Products</Link></li>
              <li><Link to="/products?category=Electronics">Electronics</Link></li>
              <li><Link to="/products?category=Sports">Sports</Link></li>
              <li><Link to="/products?category=Home">Home & Kitchen</Link></li>
              <li><Link to="/products?category=Fashion">Fashion</Link></li>
            </ul>
          </Col>
          
          <Col md={2} className="mb-4">
            <h5>Support</h5>
            <ul className="list-unstyled">
              <li><a href="#contact">Contact Us</a></li>
              <li><a href="#shipping">Shipping Info</a></li>
              <li><a href="#returns">Returns</a></li>
              <li><a href="#faq">FAQ</a></li>
              <li><a href="#help">Help Center</a></li>
            </ul>
          </Col>
          
          <Col md={2} className="mb-4">
            <h5>Account</h5>
            <ul className="list-unstyled">
              <li><Link to="/login">Login</Link></li>
              <li><Link to="/register">Register</Link></li>
              <li><Link to="/profile">My Profile</Link></li>
              <li><Link to="/orders">Order History</Link></li>
              <li><Link to="/cart">Shopping Cart</Link></li>
            </ul>
          </Col>
          
          <Col md={2} className="mb-4">
            <h5>Company</h5>
            <ul className="list-unstyled">
              <li><a href="#about">About Us</a></li>
              <li><a href="#careers">Careers</a></li>
              <li><a href="#press">Press</a></li>
              <li><a href="#privacy">Privacy Policy</a></li>
              <li><a href="#terms">Terms of Service</a></li>
            </ul>
          </Col>
        </Row>
        
        <hr className="my-4" />
        
        <Row className="align-items-center">
          <Col md={6}>
            <p className="mb-0 text-muted">
              © 2024 ShopHub. All rights reserved.
            </p>
          </Col>
          <Col md={6} className="text-md-end">
            <p className="mb-0 text-muted">
              Made with ❤️ for modern e-commerce
            </p>
          </Col>
        </Row>
      </Container>
    </footer>
  );
}

export default Footer; 