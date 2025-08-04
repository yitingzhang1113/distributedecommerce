import React, { useState, useEffect } from 'react';
import { Container, Row, Col, Card, Button, Badge, Form, Spinner } from 'react-bootstrap';
import { Link } from 'react-router-dom';
import { FaStar, FaShoppingCart, FaEye, FaFilter } from 'react-icons/fa';
import axios from 'axios';
import { useCart } from '../context/CartContext';
import { toast } from 'react-toastify';

function ProductList() {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [filteredProducts, setFilteredProducts] = useState([]);
  const [selectedCategory, setSelectedCategory] = useState('');
  const [searchTerm, setSearchTerm] = useState('');
  const [sortBy, setSortBy] = useState('name');
  const { addToCart } = useCart();

  useEffect(() => {
    fetchProducts();
  }, []);

  useEffect(() => {
    filterAndSortProducts();
  }, [products, selectedCategory, searchTerm, sortBy]);

  const fetchProducts = async () => {
    try {
      const response = await axios.get('/api/products');
      setProducts(response.data);
    } catch (error) {
      console.error('Error fetching products:', error);
      toast.error('Failed to load products');
    } finally {
      setLoading(false);
    }
  };

  const filterAndSortProducts = () => {
    let filtered = [...products];

    // Filter by category
    if (selectedCategory) {
      filtered = filtered.filter(product => 
        product.category.toLowerCase() === selectedCategory.toLowerCase()
      );
    }

    // Filter by search term
    if (searchTerm) {
      filtered = filtered.filter(product =>
        product.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
        product.description.toLowerCase().includes(searchTerm.toLowerCase())
      );
    }

    // Sort products
    filtered.sort((a, b) => {
      switch (sortBy) {
        case 'name':
          return a.name.localeCompare(b.name);
        case 'price-low':
          return a.price - b.price;
        case 'price-high':
          return b.price - a.price;
        case 'newest':
          return new Date(b.createdAt) - new Date(a.createdAt);
        default:
          return 0;
      }
    });

    setFilteredProducts(filtered);
  };

  const handleAddToCart = (product) => {
    addToCart(product);
    toast.success(`${product.name} added to cart!`);
  };

  const getCategories = () => {
    const categories = [...new Set(products.map(product => product.category))];
    return categories;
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

  return (
    <Container className="py-5">
      <Row className="mb-4">
        <Col>
          <h1>All Products</h1>
          <p className="text-muted">
            Discover our amazing collection of products
          </p>
        </Col>
      </Row>

      {/* Filters */}
      <Row className="mb-4">
        <Col md={3}>
          <Form.Group>
            <Form.Label>Category</Form.Label>
            <Form.Select
              value={selectedCategory}
              onChange={(e) => setSelectedCategory(e.target.value)}
            >
              <option value="">All Categories</option>
              {getCategories().map(category => (
                <option key={category} value={category}>
                  {category}
                </option>
              ))}
            </Form.Select>
          </Form.Group>
        </Col>
        
        <Col md={3}>
          <Form.Group>
            <Form.Label>Search</Form.Label>
            <Form.Control
              type="text"
              placeholder="Search products..."
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
            />
          </Form.Group>
        </Col>
        
        <Col md={3}>
          <Form.Group>
            <Form.Label>Sort By</Form.Label>
            <Form.Select
              value={sortBy}
              onChange={(e) => setSortBy(e.target.value)}
            >
              <option value="name">Name</option>
              <option value="price-low">Price: Low to High</option>
              <option value="price-high">Price: High to Low</option>
              <option value="newest">Newest First</option>
            </Form.Select>
          </Form.Group>
        </Col>
        
        <Col md={3} className="d-flex align-items-end">
          <Button
            variant="outline-secondary"
            onClick={() => {
              setSelectedCategory('');
              setSearchTerm('');
              setSortBy('name');
            }}
          >
            <FaFilter className="me-1" />
            Clear Filters
          </Button>
        </Col>
      </Row>

      {/* Results Count */}
      <Row className="mb-3">
        <Col>
          <p className="text-muted">
            Showing {filteredProducts.length} of {products.length} products
          </p>
        </Col>
      </Row>

      {/* Products Grid */}
      {filteredProducts.length === 0 ? (
        <Row>
          <Col className="text-center py-5">
            <h4>No products found</h4>
            <p className="text-muted">
              Try adjusting your search or filter criteria
            </p>
            <Button
              variant="outline-primary"
              onClick={() => {
                setSelectedCategory('');
                setSearchTerm('');
                setSortBy('name');
              }}
            >
              Clear All Filters
            </Button>
          </Col>
        </Row>
      ) : (
        <Row>
          {filteredProducts.map((product) => (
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
                  {product.stockQuantity === 0 && (
                    <Badge 
                      bg="danger" 
                      className="position-absolute top-0 start-0 m-2"
                    >
                      Out of Stock
                    </Badge>
                  )}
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
      )}
    </Container>
  );
}

export default ProductList; 