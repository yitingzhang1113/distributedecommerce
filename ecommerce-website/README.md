# ShopHub - React E-commerce Website

A modern, responsive e-commerce website built with React that integrates with the Spring Boot microservices backend.

## 🚀 Quick Start

### Prerequisites
- Node.js (v16 or higher)
- npm or yarn
- Backend microservices running (see main project README)

### Installation & Setup

1. **Install dependencies:**
   ```bash
   npm install
   ```

2. **Start the development server:**
   ```bash
   npm start
   ```

3. **Open your browser:**
   Navigate to [http://localhost:3000](http://localhost:3000)

## 🛠️ Available Scripts

- `npm start` - Start development server
- `npm build` - Build for production
- `npm test` - Run tests
- `npm eject` - Eject from Create React App

## 📁 Project Structure

```
src/
├── components/          # Reusable UI components
│   ├── Header.js       # Navigation header
│   └── Footer.js       # Site footer
├── context/            # React Context providers
│   ├── AuthContext.js  # Authentication state
│   └── CartContext.js  # Shopping cart state
├── pages/              # Page components
│   ├── Home.js         # Homepage
│   ├── ProductList.js  # Product catalog
│   ├── ProductDetail.js # Product details
│   ├── Cart.js         # Shopping cart
│   ├── Checkout.js     # Checkout process
│   ├── Login.js        # User login
│   ├── Register.js     # User registration
│   ├── UserProfile.js  # User profile
│   └── OrderHistory.js # Order history
├── App.js              # Main app component
└── index.js            # App entry point
```

## 🔧 Features

### ✅ Implemented
- **Responsive Design** - Works on desktop, tablet, and mobile
- **Product Catalog** - Browse and search products
- **Shopping Cart** - Add, remove, and update quantities
- **User Authentication** - Login/register functionality
- **Product Details** - Detailed product information
- **Modern UI** - Bootstrap 5 with custom styling
- **State Management** - React Context for global state
- **API Integration** - Connects to Spring Boot backend

### 🚧 In Development
- **Checkout Process** - Payment integration
- **User Profile** - Account management
- **Order History** - Past orders tracking
- **Search & Filtering** - Advanced product search
- **Reviews & Ratings** - Product reviews system

## 🌐 API Integration

The frontend connects to the following backend services:

- **Product Service** (`/api/products`) - Product catalog and details
- **User Service** (`/api/users`) - User management and authentication
- **Order Service** (`/api/orders`) - Order processing
- **Gateway Service** (`http://localhost:8080`) - API gateway

## 🎨 Styling

- **Bootstrap 5** - Responsive CSS framework
- **React Bootstrap** - Bootstrap components for React
- **Custom CSS** - Additional styling in `App.css`
- **React Icons** - Icon library
- **React Toastify** - Toast notifications

## 🔒 Authentication

The app uses JWT tokens for authentication:
- Tokens stored in localStorage
- Automatic token verification on app start
- Protected routes for authenticated users
- Automatic logout on token expiration

## 🛒 Shopping Cart

Features:
- Add/remove products
- Update quantities
- Persistent storage (localStorage)
- Real-time total calculation
- Cart item count in header

## 📱 Responsive Design

The website is fully responsive and optimized for:
- **Desktop** (1200px+)
- **Tablet** (768px - 1199px)
- **Mobile** (320px - 767px)

## 🚀 Deployment

### Build for Production
```bash
npm run build
```

### Deploy Options
- **Netlify** - Drag and drop the `build` folder
- **Vercel** - Connect your GitHub repository
- **AWS S3** - Upload the `build` folder
- **Docker** - Use the provided Dockerfile

## 🔧 Troubleshooting

### Common Issues

1. **Port 3000 already in use:**
   ```bash
   # Kill the process
   lsof -ti:3000 | xargs kill -9
   # Or use a different port
   PORT=3001 npm start
   ```

2. **Backend connection issues:**
   - Ensure backend services are running
   - Check proxy configuration in `package.json`
   - Verify API endpoints are accessible

3. **Dependency issues:**
   ```bash
   # Clear cache and reinstall
   rm -rf node_modules package-lock.json
   npm install
   ```

4. **React version conflicts:**
   ```bash
   # Run the fix script
   chmod +x fix-imports.sh
   ./fix-imports.sh
   ```

## 📞 Support

If you encounter any issues:
1. Check the troubleshooting section above
2. Ensure all dependencies are properly installed
3. Verify backend services are running
4. Check browser console for errors

## 🎯 Next Steps

To enhance the e-commerce website:

1. **Add Payment Integration** (Stripe, PayPal)
2. **Implement Search & Filters**
3. **Add Product Reviews**
4. **Create Admin Dashboard**
5. **Add Email Notifications**
6. **Implement Wishlist Feature**
7. **Add Social Login**
8. **Create Mobile App**

---

**Happy Shopping! 🛍️** 