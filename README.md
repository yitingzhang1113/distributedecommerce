# 🚀 电商微服务项目 - 个性化改造指南

## 项目概述
这是一个基于Spring Boot的微服务架构项目，包含完整的电商业务功能。本项目基于 `EmbarkXOfficial/ecom-microservices` 进行个性化改造，适合作为SDE简历项目、创业项目或技术展示。

## 🎯 项目特色

- ✅ **完整微服务架构** - Gateway、Product、User、Order、Notification服务
- ✅ **现代化技术栈** - Spring Boot + Spring Cloud + Docker + Kubernetes
- ✅ **监控运维** - Prometheus + Grafana + Zipkin + ELK Stack
- ✅ **前端应用** - React电商网站 + 响应式设计
- ✅ **容器化部署** - Docker Compose + 一键启动
- ✅ **个性化改造** - 详细的改造指南和工具

## 🚀 快速开始

### 1. 启动所有服务
```bash
# 给脚本执行权限
chmod +x quick-start.sh check-status.sh

# 启动所有微服务
./quick-start.sh
```

### 2. 检查服务状态
```bash
# 检查所有服务状态
./check-status.sh
```

### 3. 访问应用
- **React电商网站**: http://localhost:3000
- **API Gateway**: http://localhost:8080
- **监控面板**: http://localhost:3000 (Grafana)
- **服务注册**: http://localhost:8761 (Eureka)

## 📋 项目改造指南

详细的项目改造指南请查看：[PROJECT_TRANSFORMATION_GUIDE.md](./PROJECT_TRANSFORMATION_GUIDE.md)

### 🎯 改造方向选择

1. **SDE简历项目** - 展示技术深度和架构能力
2. **后端微服务展示** - 展示微服务设计和实现
3. **电商创业项目** - 展示业务理解和功能实现
4. **AI电商项目** - 展示前沿技术应用

### 🛠️ 技术栈升级

- [ ] 数据库：MySQL → PostgreSQL
- [ ] 搜索：引入 ElasticSearch
- [ ] 缓存：Redis 优化
- [ ] 消息队列：Kafka 增强
- [ ] 监控：Prometheus + Grafana
- [ ] 日志：ELK Stack
- [ ] 认证：JWT + OAuth2

## 🏗️ 系统架构

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   React Frontend│    │   Mobile App    │    │   Admin Panel   │
└─────────┬───────┘    └─────────┬───────┘    └─────────┬───────┘
          │                      │                      │
          └──────────────────────┼──────────────────────┘
                                 │
                    ┌─────────────▼─────────────┐
                    │    API Gateway (8080)     │
                    └─────────────┬─────────────┘
                                  │
        ┌─────────────────────────┼─────────────────────────┐
        │                         │                         │
┌───────▼────────┐    ┌───────────▼──────────┐    ┌────────▼────────┐
│ Product Service│    │   User Service       │    │  Order Service  │
│   (8081)       │    │   (8082)             │    │   (8083)        │
└────────────────┘    └──────────────────────┘    └─────────────────┘
        │                         │                         │
        └─────────────────────────┼─────────────────────────┘
                                  │
                    ┌─────────────▼─────────────┐
                    │   Notification Service    │
                    │        (8084)             │
                    └───────────────────────────┘
```

## 📊 监控和运维

### 监控面板
- **Grafana**: http://localhost:3000 - 数据可视化
- **Prometheus**: http://localhost:9090 - 指标收集
- **Zipkin**: http://localhost:9411 - 链路追踪
- **Eureka**: http://localhost:8761 - 服务注册

### 数据库管理
- **pgAdmin**: http://localhost:5050 - PostgreSQL管理
- **MongoDB Compass**: 连接 localhost:27017

## 🔧 开发工具

### 推荐工具
- **IDE**: IntelliJ IDEA / VS Code
- **API测试**: Postman / Insomnia
- **数据库管理**: DBeaver / pgAdmin
- **监控**: Grafana Dashboard
- **日志**: Kibana
- **版本控制**: Git + GitHub

### 快速命令
```bash
# 启动服务
./quick-start.sh

# 检查状态
./check-status.sh

# 查看日志
docker-compose logs -f [service-name]

# 重启服务
docker-compose restart [service-name]

# 停止服务
docker-compose down
```

## 📈 项目展示建议

### 简历亮点
1. **技术栈**: Spring Boot + Spring Cloud + Docker + Kubernetes
2. **架构设计**: 微服务架构 + 事件驱动 + CQRS
3. **性能优化**: 缓存 + 异步处理 + 负载均衡
4. **监控运维**: 全链路追踪 + 指标监控 + 日志分析
5. **业务理解**: 电商核心流程 + 秒杀系统 + 推荐算法

### 项目演示
1. **功能演示**: 完整的购物流程
2. **性能演示**: 压力测试结果
3. **架构演示**: 系统架构图 + 部署图
4. **监控演示**: 实时监控面板

## 🎯 下一步行动

1. **选择项目定位** - 确定改造方向
2. **制定改造计划** - 参考改造指南
3. **搭建开发环境** - 使用提供的脚本
4. **开始代码改造** - 按阶段进行
5. **测试和部署** - 验证功能
6. **文档完善** - 准备项目展示

## 📚 相关文档

- [项目改造指南](./PROJECT_TRANSFORMATION_GUIDE.md)
- [数据库指南](./DATABASE_GUIDE.md)
- [CSV数据格式](./CSV_DATA_FORMAT.md)
- [前端开发指南](./ecommerce-website/README.md)

---

**💡 提示**: 这个项目将成为你技术能力的展示窗口，投入时间和精力是值得的！

## 如何自定义成你自己的项目

## 如何自定义成你自己的项目

### 1. 修改包名和项目名
将所有服务中的包名从 `com.ecommerce` 改为你自己的包名，例如：
- `com.yourcompany.yourproject`
- `com.yourname.yourdomain`

### 2. 修改服务名称
将各个服务的名称改为符合你业务需求的名称：
- `gateway` → `your-gateway`
- `user-service` → `your-user-service`
- `product-service` → `your-product-service`
- `order-service` → `your-order-service`
- `notification-service` → `your-notification-service`

### 3. 修改数据模型
根据你的业务需求修改各个服务的数据模型：
- 用户模型 (User.java)
- 商品模型 (Product.java)
- 订单模型 (Order.java)

### 4. 修改数据库配置
更新数据库连接信息、用户名、密码等配置。

### 5. 修改Docker镜像名
将所有Docker镜像名改为你自己的镜像仓库地址。

## 商品数据说明

### 原始项目状态
- **没有预设商品数据** - 项目启动时数据库为空
- **只有API接口** - 需要通过API手动添加商品
- **Postman集合** - 包含示例商品数据的API请求

### 已添加的示例数据
我已经为项目添加了数据初始化器，包含：

#### 商品数据 (5个示例商品)
- iPhone 16 Pro - $1099.99
- MacBook Pro 14 - $1999.99  
- Nike Air Max 270 - $129.99
- Samsung 4K Smart TV - $799.99
- Coffee Maker - $89.99

#### 用户数据 (3个示例用户)
- John Doe (customer)
- Jane Smith (customer)  
- Admin User (admin)

### 如何添加更多数据
1. **CSV批量导入** - 将CSV文件放在 `product/src/main/resources/data/products.csv`
2. **通过API接口** - 使用Postman集合中的请求
3. **修改初始化器** - 编辑 `DataInitializer.java` 文件
4. **直接操作数据库** - 通过pgAdmin或MongoDB客户端

### CSV数据导入功能
我已经为你添加了CSV数据导入功能：

#### 支持的字段
- `name` - 商品名称 (必需)
- `description` - 商品描述 (必需)  
- `price` - 价格 (必需)
- `stockQuantity` - 库存数量 (必需)
- `category` - 商品分类 (必需)
- `imageUrl` - 图片URL (可选)

#### 使用方法
1. 准备CSV文件，格式参考 `product/src/main/resources/data/products.csv`
2. 将文件放在 `product/src/main/resources/data/products.csv`
3. 启动应用，系统会自动导入数据
4. 查看详细格式说明：`CSV_DATA_FORMAT.md`

## 快速开始

1. 克隆项目
2. 修改配置信息
3. 运行 `docker-compose up -d`
4. 访问各个服务
5. 查看自动初始化的示例数据

## 数据库配置

### 🗄️ 数据库类型
- **PostgreSQL**: 商品和订单数据 (端口 5432)
- **MongoDB**: 用户和通知数据 (端口 27017)
- **Redis**: 缓存 (端口 6379)

### 📊 数据库管理工具
- **pgAdmin**: http://localhost:5050 (PostgreSQL管理)
- **MongoDB Compass**: 连接 mongodb://localhost:27017
- **RabbitMQ Management**: http://localhost:15672

### 🔧 数据库访问
```bash
# PostgreSQL
用户名: embarkx
密码: embarkx
数据库: productdb, orderdb

# MongoDB
连接: mongodb://localhost:27017
数据库: ecom_user, ecom_notification
```

详细数据库配置请查看: `DATABASE_GUIDE.md`

## 服务端口
- Gateway: 8080
- Eureka: 8761
- Config Server: 8888
- Keycloak: 8443
- Grafana: 3000
- Prometheus: 9090
- PostgreSQL: 5432
- MongoDB: 27017
- pgAdmin: 5050 