#!/bin/bash

echo "🚀 Starting ShopHub E-Commerce Website..."

# Check if node_modules exists
if [ ! -d "node_modules" ]; then
    echo "📦 Installing dependencies..."
    npm install
fi

# Check if backend is running
echo "🔍 Checking if backend is running..."
if curl -s http://localhost:8080/api/products > /dev/null; then
    echo "✅ Backend is running on http://localhost:8080"
else
    echo "⚠️  Warning: Backend is not running on http://localhost:8080"
    echo "   Please start your microservices backend first:"
    echo "   cd ../deploy/docker && docker-compose up -d"
    echo ""
fi

# Start the development server
echo "🌐 Starting development server..."
echo "   Website will be available at: http://localhost:3000"
echo "   Press Ctrl+C to stop the server"
echo ""

npm start 