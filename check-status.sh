#!/bin/bash

echo "🔍 电商微服务项目状态检查"
echo "=========================="

# 检查Docker容器状态
echo "📦 检查Docker容器状态..."
docker ps --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}" | grep -E "(gateway|product|user|order|eureka|config|postgres|mongo|redis|kafka)"

echo -e "\n🔌 检查端口占用..."
echo "Gateway (8080): $(lsof -i :8080 > /dev/null 2>&1 && echo "✅ 运行中" || echo "❌ 未运行")"
echo "Eureka (8761): $(lsof -i :8761 > /dev/null 2>&1 && echo "✅ 运行中" || echo "❌ 未运行")"
echo "Config (8888): $(lsof -i :8888 > /dev/null 2>&1 && echo "✅ 运行中" || echo "❌ 未运行")"
echo "PostgreSQL (5432): $(lsof -i :5432 > /dev/null 2>&1 && echo "✅ 运行中" || echo "❌ 未运行")"
echo "MongoDB (27017): $(lsof -i :27017 > /dev/null 2>&1 && echo "✅ 运行中" || echo "❌ 未运行")"
echo "Redis (6379): $(lsof -i :6379 > /dev/null 2>&1 && echo "✅ 运行中" || echo "❌ 未运行")"
echo "Kafka (9092): $(lsof -i :9092 > /dev/null 2>&1 && echo "✅ 运行中" || echo "❌ 未运行")"

echo -e "\n🌐 检查API连接..."
echo "Gateway Health: $(curl -s -o /dev/null -w "%{http_code}" http://localhost:8080/actuator/health 2>/dev/null || echo "连接失败")"
echo "Products API: $(curl -s -o /dev/null -w "%{http_code}" http://localhost:8080/api/products 2>/dev/null || echo "连接失败")"
echo "Users API: $(curl -s -o /dev/null -w "%{http_code}" http://localhost:8080/api/users 2>/dev/null || echo "连接失败")"

echo -e "\n📊 检查监控服务..."
echo "Grafana (3000): $(lsof -i :3000 > /dev/null 2>&1 && echo "✅ 运行中" || echo "❌ 未运行")"
echo "Prometheus (9090): $(lsof -i :9090 > /dev/null 2>&1 && echo "✅ 运行中" || echo "❌ 未运行")"
echo "Zipkin (9411): $(lsof -i :9411 > /dev/null 2>&1 && echo "✅ 运行中" || echo "❌ 未运行")"

echo -e "\n🎯 项目改造状态:"
echo "✅ 基础微服务架构: 已完成"
echo "✅ Docker容器化: 已完成"
echo "✅ 监控系统: 已完成"
echo "✅ React前端: 已完成"
echo "🔄 个性化改造: 待开始"

echo -e "\n📋 下一步建议:"
echo "1. 查看 PROJECT_TRANSFORMATION_GUIDE.md"
echo "2. 选择项目定位 (SDE简历/创业项目/AI电商)"
echo "3. 开始个性化改造"
echo "4. 添加新功能模块"
echo "5. 优化性能和监控"

echo -e "\n💡 快速命令:"
echo "启动服务: ./quick-start.sh"
echo "查看日志: docker-compose logs -f [service-name]"
echo "重启服务: docker-compose restart [service-name]"
echo "停止服务: docker-compose down" 