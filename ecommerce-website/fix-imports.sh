#!/bin/bash

echo "🔧 Fixing React dependency issues..."

# Clear everything
echo "🧹 Clearing all cached files..."
rm -rf node_modules package-lock.json .cache build

# Clear npm cache
echo "🗑️ Clearing npm cache..."
npm cache clean --force

# Reinstall dependencies
echo "📦 Reinstalling dependencies..."
npm install

# Clear React cache again
echo "🧹 Clearing React cache..."
rm -rf .cache build

echo "✅ Fix complete! Try running 'npm start' again." 