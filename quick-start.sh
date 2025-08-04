#!/bin/bash

echo "🚀 电商微服务项目快速启动脚本"
echo "=================================="

# 检查Docker是否运行
if ! docker info > /dev/null 2>&1; then
    echo "❌ Docker未运行，请先启动Docker"
    exit 1
fi

echo "✅ Docker已运行"

# 检查当前目录
if [ ! -f "docker-compose.yml" ]; then
    echo "❌ 请在项目根目录运行此脚本"
    exit 1
fi

echo "✅ 项目目录检查通过"

# 启动所有服务
echo "📦 启动微服务架构..."
cd deploy/docker
docker-compose up -d

echo "⏳ 等待服务启动..."
sleep 30

# 检查服务状态
echo "🔍 检查服务状态..."
docker ps --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}" | grep -E "(gateway|product|user|order|eureka|config)"

# 测试API
echo "📡 测试API连接..."
sleep 10

echo "1. 测试Gateway服务..."
curl -s -o /dev/null -w "%{http_code}" http://localhost:8080/actuator/health

echo -e "\n2. 测试Product服务..."
curl -s -o /dev/null -w "%{http_code}" http://localhost:8080/api/products

echo -e "\n3. 测试User服务..."
curl -s -o /dev/null -w "%{http_code}" http://localhost:8080/api/users

echo -e "\n4. 测试Order服务..."
curl -s -o /dev/null -w "%{http_code}" http://localhost:8080/api/orders

echo -e "\n\n🎉 服务启动完成！"
echo "=================================="
echo "📊 监控面板:"
echo "  - Grafana: http://localhost:3000"
echo "  - Prometheus: http://localhost:9090"
echo "  - Zipkin: http://localhost:9411"
echo "  - Eureka: http://localhost:8761"
echo "  - pgAdmin: http://localhost:5050"
echo ""
echo "🛍️ 前端应用:"
echo "  - React电商网站: http://localhost:3000"
echo ""
echo "🔧 下一步:"
echo "  1. 查看 PROJECT_TRANSFORMATION_GUIDE.md"
echo "  2. 选择你的项目定位"
echo "  3. 开始个性化改造"
echo ""
echo "💡 提示: 使用 'docker-compose logs -f [service-name]' 查看服务日志" 