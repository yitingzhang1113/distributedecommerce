import React, { useState, useEffect } from 'react';
import { Container, Row, Col, Card, Button, Badge } from 'react-bootstrap';
import { Link } from 'react-router-dom';
import { FaStar, FaShoppingCart, FaEye } from 'react-icons/fa';
import axios from 'axios';
import { useCart } from '../context/CartContext';
import { toast } from 'react-toastify';

function Home() {
  const [featuredProducts, setFeaturedProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const { addToCart } = useCart();

  useEffect(() => {
    fetchFeaturedProducts();
  }, []);

  const fetchFeaturedProducts = async () => {
    try {
      const response = await axios.get('/api/products');
      // Get first 6 products as featured
      setFeaturedProducts(response.data.slice(0, 6));
    } catch (error) {
      console.error('Error fetching products:', error);
      toast.error('Failed to load products');
    } finally {
      setLoading(false);
    }
  };

  const handleAddToCart = (product) => {
    addToCart(product);
    toast.success(`${product.name} added to cart!`);
  };

  if (loading) {
    return (
      <div className="loading-spinner">
        <div className="spinner-border text-primary" role="status">
          <span className="visually-hidden">Loading...</span>
        </div>
      </div>
    );
  }

  return (
    <div>
      {/* Hero Section */}
      <section className="hero-section">
        <Container>
          <Row className="justify-content-center">
            <Col md={8} className="text-center">
              <h1 className="hero-title">Welcome to ShopHub</h1>
              <p className="hero-subtitle">
                Discover amazing products at unbeatable prices. 
                Shop the latest trends and find your perfect match.
              </p>
              <div className="d-flex justify-content-center gap-3">
                <Button as={Link} to="/products" variant="light" size="lg">
                  Shop Now
                </Button>
                <Button as={Link} to="/products" variant="outline-light" size="lg">
                  View Categories
                </Button>
              </div>
            </Col>
          </Row>
        </Container>
      </section>

      {/* Featured Products */}
      <section className="py-5">
        <Container>
          <Row className="mb-4">
            <Col>
              <h2 className="text-center mb-3">Featured Products</h2>
              <p className="text-center text-muted">
                Handpicked products just for you
              </p>
            </Col>
          </Row>

          <Row>
            {featuredProducts.map((product) => (
              <Col key={product.id} lg={4} md={6} className="mb-4">
                <Card className="product-card h-100">
                  <div className="position-relative">
                    <Card.Img
                      variant="top"
                      src={product.imageUrl || 'https://via.placeholder.com/300x200?text=Product'}
                      className="product-image"
                      alt={product.name}
                    />
                    <Badge 
                      bg="success" 
                      className="position-absolute top-0 end-0 m-2"
                    >
                      {product.category}
                    </Badge>
                  </div>
                  <Card.Body className="product-info d-flex flex-column">
                    <Card.Title className="product-title">
                      {product.name}
                    </Card.Title>
                    <Card.Text className="text-muted mb-2">
                      {product.description.length > 100 
                        ? `${product.description.substring(0, 100)}...` 
                        : product.description
                      }
                    </Card.Text>
                    <div className="d-flex align-items-center mb-2">
                      <div className="text-warning me-2">
                        <FaStar />
                        <FaStar />
                        <FaStar />
                        <FaStar />
                        <FaStar />
                      </div>
                      <small className="text-muted">(4.5)</small>
                    </div>
                    <div className="mt-auto">
                      <div className="d-flex justify-content-between align-items-center mb-3">
                        <span className="product-price">${product.price}</span>
                        <small className="text-muted">
                          Stock: {product.stockQuantity}
                        </small>
                      </div>
                      <div className="d-flex gap-2">
                        <Button
                          variant="primary"
                          size="sm"
                          className="flex-fill"
                          onClick={() => handleAddToCart(product)}
                          disabled={product.stockQuantity === 0}
                        >
                          <FaShoppingCart className="me-1" />
                          Add to Cart
                        </Button>
                        <Button
                          as={Link}
                          to={`/products/${product.id}`}
                          variant="outline-primary"
                          size="sm"
                        >
                          <FaEye />
                        </Button>
                      </div>
                    </div>
                  </Card.Body>
                </Card>
              </Col>
            ))}
          </Row>

          <Row className="mt-4">
            <Col className="text-center">
              <Button as={Link} to="/products" variant="outline-primary" size="lg">
                View All Products
              </Button>
            </Col>
          </Row>
        </Container>
      </section>

      {/* Categories Section */}
      <section className="py-5 bg-light">
        <Container>
          <Row className="mb-4">
            <Col>
              <h2 className="text-center mb-3">Shop by Category</h2>
              <p className="text-center text-muted">
                Find what you're looking for
              </p>
            </Col>
          </Row>

          <Row>
            {['Electronics', 'Sports', 'Home & Kitchen', 'Fashion'].map((category) => (
              <Col key={category} md={3} className="mb-4">
                <Card className="text-center h-100 category-card">
                  <Card.Body>
                    <div className="mb-3">
                      <i className="fas fa-mobile-alt fa-3x text-primary"></i>
                    </div>
                    <Card.Title>{category}</Card.Title>
                    <Button 
                      as={Link} 
                      to={`/products?category=${category}`}
                      variant="outline-primary"
                      size="sm"
                    >
                      Browse {category}
                    </Button>
                  </Card.Body>
                </Card>
              </Col>
            ))}
          </Row>
        </Container>
      </section>

      {/* Features Section */}
      <section className="py-5">
        <Container>
          <Row>
            <Col md={4} className="text-center mb-4">
              <div className="mb-3">
                <i className="fas fa-shipping-fast fa-3x text-primary"></i>
              </div>
              <h4>Fast Shipping</h4>
              <p className="text-muted">
                Get your orders delivered quickly and safely
              </p>
            </Col>
            <Col md={4} className="text-center mb-4">
              <div className="mb-3">
                <i className="fas fa-shield-alt fa-3x text-primary"></i>
              </div>
              <h4>Secure Payment</h4>
              <p className="text-muted">
                Your payment information is always protected
              </p>
            </Col>
            <Col md={4} className="text-center mb-4">
              <div className="mb-3">
                <i className="fas fa-headset fa-3x text-primary"></i>
              </div>
              <h4>24/7 Support</h4>
              <p className="text-muted">
                Our customer support team is always here to help
              </p>
            </Col>
          </Row>
        </Container>
      </section>
    </div>
  );
}

export default Home; 