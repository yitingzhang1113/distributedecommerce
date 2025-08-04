import React, { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { Container, Row, Col, Button, Badge, Spinner, Alert } from 'react-bootstrap';
import { FaStar, FaShoppingCart, FaArrowLeft } from 'react-icons/fa';
import axios from 'axios';
import { useCart } from '../context/CartContext';
import { toast } from 'react-toastify';

function ProductDetail() {
  const { id } = useParams();
  const [product, setProduct] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const { addToCart } = useCart();

  useEffect(() => {
    fetchProduct();
  }, [id]);

  const fetchProduct = async () => {
    try {
      setLoading(true);
      const response = await axios.get(`/api/products/${id}`);
      setProduct(response.data);
    } catch (error) {
      console.error('Error fetching product:', error);
      setError('Failed to load product details');
      toast.error('Failed to load product details');
    } finally {
      setLoading(false);
    }
  };

  const handleAddToCart = () => {
    addToCart(product);
    toast.success(`${product.name} added to cart!`);
  };

  if (loading) {
    return (
      <Container className="py-5">
        <div className="loading-spinner">
          <Spinner animation="border" variant="primary" />
        </div>
      </Container>
    );
  }

  if (error || !product) {
    return (
      <Container className="py-5">
        <Alert variant="danger">
          <Alert.Heading>Error</Alert.Heading>
          <p>{error || 'Product not found'}</p>
          <Button as={Link} to="/products" variant="outline-danger">
            Back to Products
          </Button>
        </Alert>
      </Container>
    );
  }

  return (
    <Container className="py-5">
      <Row className="mb-4">
        <Col>
          <Button as={Link} to="/products" variant="outline-primary" className="mb-3">
            <FaArrowLeft className="me-1" />
            Back to Products
          </Button>
        </Col>
      </Row>

      <Row>
        <Col lg={6}>
          <img
            src={product.imageUrl || 'https://via.placeholder.com/500x400?text=Product'}
            alt={product.name}
            className="product-detail-image w-100"
          />
        </Col>
        <Col lg={6}>
          <div className="product-detail-info">
            <Badge bg="success" className="mb-2">{product.category}</Badge>
            <h1 className="product-detail-title">{product.name}</h1>
            <div className="d-flex align-items-center mb-3">
              <div className="text-warning me-2">
                <FaStar />
                <FaStar />
                <FaStar />
                <FaStar />
                <FaStar />
              </div>
              <span className="text-muted">(4.5) - 128 reviews</span>
            </div>
            <h2 className="product-detail-price">${product.price}</h2>
            <p className="product-detail-description">{product.description}</p>
            
            <div className="mb-4">
              <strong>Availability:</strong>
              {product.stockQuantity > 0 ? (
                <span className="text-success ms-2">In Stock ({product.stockQuantity} available)</span>
              ) : (
                <span className="text-danger ms-2">Out of Stock</span>
              )}
            </div>

            <div className="d-grid gap-2 d-md-block">
              <Button
                variant="primary"
                size="lg"
                onClick={handleAddToCart}
                disabled={product.stockQuantity === 0}
                className="me-2"
              >
                <FaShoppingCart className="me-1" />
                Add to Cart
              </Button>
              <Button variant="outline-primary" size="lg">
                Buy Now
              </Button>
            </div>

            <hr className="my-4" />

            <div>
              <h5>Product Features</h5>
              <ul>
                <li>High quality materials</li>
                <li>Durable construction</li>
                <li>1 year warranty</li>
                <li>Free shipping</li>
              </ul>
            </div>
          </div>
        </Col>
      </Row>
    </Container>
  );
}

export default ProductDetail; 