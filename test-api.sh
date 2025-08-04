#!/bin/bash

echo "🔍 Testing API connectivity..."

# Wait for services to be ready
echo "⏳ Waiting for services to start..."
sleep 60

# Test API endpoints
echo "📡 Testing API endpoints..."

echo "1. Testing products API..."
curl -s http://localhost:8080/api/products | head -5

echo -e "\n2. Testing users API..."
curl -s http://localhost:8080/api/users | head -5

echo -e "\n3. Testing orders API..."
curl -s http://localhost:8080/api/orders | head -5

echo -e "\n✅ API test completed!" 