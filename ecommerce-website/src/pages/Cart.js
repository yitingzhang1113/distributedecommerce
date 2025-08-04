import React from 'react';
import { Container, Row, Col, Card, Button, Form, Alert } from 'react-bootstrap';
import { Link, useNavigate } from 'react-router-dom';
import { FaTrash, FaArrowLeft, FaShoppingCart } from 'react-icons/fa';
import { useCart } from '../context/CartContext';
import { toast } from 'react-toastify';

function Cart() {
  const { cartItems, removeFromCart, updateQuantity, getCartTotal, clearCart } = useCart();
  const navigate = useNavigate();

  const handleQuantityChange = (productId, newQuantity) => {
    if (newQuantity < 1) {
      removeFromCart(productId);
      toast.info('Item removed from cart');
    } else {
      updateQuantity(productId, newQuantity);
    }
  };

  const handleRemoveItem = (productId, productName) => {
    removeFromCart(productId);
    toast.success(`${productName} removed from cart`);
  };

  const handleClearCart = () => {
    if (window.confirm('Are you sure you want to clear your cart?')) {
      clearCart();
      toast.info('Cart cleared');
    }
  };

  const handleCheckout = () => {
    if (cartItems.length === 0) {
      toast.error('Your cart is empty');
      return;
    }
    navigate('/checkout');
  };

  if (cartItems.length === 0) {
    return (
      <Container className="py-5">
        <Row className="justify-content-center">
          <Col md={6} className="text-center">
            <div className="mb-4">
              <FaShoppingCart size={64} className="text-muted" />
            </div>
            <h3>Your cart is empty</h3>
            <p className="text-muted mb-4">
              Looks like you haven't added any products to your cart yet.
            </p>
            <Button as={Link} to="/products" variant="primary" size="lg">
              Start Shopping
            </Button>
          </Col>
        </Row>
      </Container>
    );
  }

  return (
    <Container className="py-5">
      <Row className="mb-4">
        <Col>
          <h1>Shopping Cart</h1>
          <p className="text-muted">
            You have {cartItems.length} item{cartItems.length !== 1 ? 's' : ''} in your cart
          </p>
        </Col>
      </Row>

      <Row>
        <Col lg={8}>
          {/* Cart Items */}
          {cartItems.map((item) => (
            <Card key={item.id} className="cart-item mb-3">
              <Row className="g-0">
                <Col md={3}>
                  <img
                    src={item.imageUrl || 'https://via.placeholder.com/150x150?text=Product'}
                    alt={item.name}
                    className="cart-item-image w-100"
                  />
                </Col>
                <Col md={9}>
                  <Card.Body>
                    <Row className="align-items-center">
                      <Col md={6}>
                        <Card.Title className="mb-1">{item.name}</Card.Title>
                        <Card.Text className="text-muted mb-2">
                          {item.category}
                        </Card.Text>
                        <div className="d-flex align-items-center">
                          <span className="product-price me-3">${item.price}</span>
                          <small className="text-muted">
                            Stock: {item.stockQuantity}
                          </small>
                        </div>
                      </Col>
                      <Col md={3}>
                        <Form.Group>
                          <Form.Label>Quantity</Form.Label>
                          <Form.Control
                            type="number"
                            min="1"
                            max={item.stockQuantity}
                            value={item.quantity}
                            onChange={(e) => handleQuantityChange(item.id, parseInt(e.target.value))}
                            style={{ width: '80px' }}
                          />
                        </Form.Group>
                      </Col>
                      <Col md={2} className="text-end">
                        <div className="mb-2">
                          <strong>${(item.price * item.quantity).toFixed(2)}</strong>
                        </div>
                        <Button
                          variant="outline-danger"
                          size="sm"
                          onClick={() => handleRemoveItem(item.id, item.name)}
                        >
                          <FaTrash />
                        </Button>
                      </Col>
                    </Row>
                  </Card.Body>
                </Col>
              </Row>
            </Card>
          ))}

          {/* Cart Actions */}
          <Row className="mt-4">
            <Col>
              <Button
                as={Link}
                to="/products"
                variant="outline-primary"
                className="me-2"
              >
                <FaArrowLeft className="me-1" />
                Continue Shopping
              </Button>
              <Button
                variant="outline-danger"
                onClick={handleClearCart}
              >
                Clear Cart
              </Button>
            </Col>
          </Row>
        </Col>

        {/* Cart Summary */}
        <Col lg={4}>
          <Card className="cart-summary">
            <Card.Header>
              <h5 className="mb-0">Order Summary</h5>
            </Card.Header>
            <Card.Body>
              <div className="d-flex justify-content-between mb-2">
                <span>Subtotal ({cartItems.length} items):</span>
                <span>${getCartTotal().toFixed(2)}</span>
              </div>
              <div className="d-flex justify-content-between mb-2">
                <span>Shipping:</span>
                <span className="text-success">Free</span>
              </div>
              <div className="d-flex justify-content-between mb-2">
                <span>Tax:</span>
                <span>${(getCartTotal() * 0.08).toFixed(2)}</span>
              </div>
              <hr />
              <div className="d-flex justify-content-between mb-3">
                <strong>Total:</strong>
                <strong className="text-primary">
                  ${(getCartTotal() * 1.08).toFixed(2)}
                </strong>
              </div>
              
              <Button
                variant="primary"
                size="lg"
                className="w-100 mb-2"
                onClick={handleCheckout}
              >
                Proceed to Checkout
              </Button>
              
              <Alert variant="info" className="mb-0">
                <small>
                  <strong>Free shipping</strong> on orders over $50
                </small>
              </Alert>
            </Card.Body>
          </Card>
        </Col>
      </Row>
    </Container>
  );
}

export default Cart; 