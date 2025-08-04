# 数据库配置指南

## 数据库架构概览

这个微服务项目使用了多种数据库技术，每个服务都有独立的数据库：

### 🗄️ 数据库类型

| 服务 | 数据库类型 | 数据库名 | 用途 |
|------|------------|----------|------|
| **Product Service** | PostgreSQL | `productdb` | 商品数据 |
| **Order Service** | PostgreSQL | `orderdb` | 订单数据 |
| **User Service** | MongoDB | `ecom_user` | 用户数据 |
| **Notification Service** | MongoDB | `ecom_notification` | 通知数据 |

## PostgreSQL 数据库

### 配置信息
- **主机**: localhost (开发环境) / postgres (Docker环境)
- **端口**: 5432
- **用户名**: embarkx
- **密码**: embarkx
- **管理工具**: pgAdmin (端口 5050)

### 数据库结构

#### Product Database (`productdb`)
```sql
-- 商品表
CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    stock_quantity INTEGER NOT NULL,
    category VARCHAR(100),
    image_url VARCHAR(500),
    active BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Order Database (`orderdb`)
```sql
-- 订单表
CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    user_id VARCHAR(255) NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(50) DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 订单项表
CREATE TABLE order_items (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT REFERENCES orders(id),
    product_id BIGINT NOT NULL,
    quantity INTEGER NOT NULL,
    price DECIMAL(10,2) NOT NULL
);
```

### 访问方式

#### 1. 通过 pgAdmin (推荐)
- **URL**: http://localhost:5050
- **邮箱**: pgadmin4@pgadmin.org
- **密码**: admin
- **服务器**: postgres:5432
- **数据库**: productdb, orderdb

#### 2. 通过命令行
```bash
# 连接到PostgreSQL
docker exec -it postgres psql -U embarkx -d productdb

# 查看表
\dt

# 查看数据
SELECT * FROM products;
```

#### 3. 通过应用API
```bash
# 获取所有商品
GET http://localhost:8080/api/products

# 创建商品
POST http://localhost:8080/api/products
```

## MongoDB 数据库

### 配置信息
- **主机**: localhost (开发环境) / mongo (Docker环境)
- **端口**: 27017
- **数据库**: ecom_user, ecom_notification

### 数据库结构

#### User Database (`ecom_user`)
```javascript
// 用户集合
{
  "_id": ObjectId,
  "keycloakId": "user-001",
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "phone": "+1-555-0101",
  "role": "CUSTOMER",
  "address": {
    "street": "123 Main Street",
    "city": "New York",
    "state": "NY",
    "country": "USA",
    "zipcode": "10001"
  },
  "createdAt": ISODate,
  "updatedAt": ISODate
}
```

### 访问方式

#### 1. 通过 MongoDB Compass
- **连接字符串**: `mongodb://localhost:27017`
- **数据库**: ecom_user

#### 2. 通过命令行
```bash
# 连接到MongoDB
docker exec -it mongo mongosh

# 切换到用户数据库
use ecom_user

# 查看集合
show collections

# 查看数据
db.users.find()
```

#### 3. 通过应用API
```bash
# 获取所有用户
GET http://localhost:8080/api/users

# 创建用户
POST http://localhost:8080/api/users
```

## 环境变量配置

### Docker环境变量
```bash
# PostgreSQL
DB_USER=embarkx
DB_PASSWORD=embarkx

# MongoDB
MONGO_URI=mongodb://mongo:27017/ecom_user

# RabbitMQ
RABBITMQ_HOST=rabbitmq
RABBITMQ_PORT=5672
RABBITMQ_USERNAME=guest
RABBITMQ_PASSWORD=guest
RABBITMQ_VHOST=guest
```

### 本地开发环境
```bash
# PostgreSQL
DB_USER=embarkx
DB_PASSWORD=embarkx

# MongoDB
MONGO_URI=mongodb://localhost:27017/ecom_user
```

## 数据初始化

### 1. 自动初始化
- 应用启动时会自动创建表结构
- CSV数据会自动导入到商品表
- 示例用户数据会自动创建

### 2. 手动初始化
```sql
-- 创建数据库
CREATE DATABASE productdb;
CREATE DATABASE orderdb;

-- 创建表 (JPA会自动创建)
-- 或者手动执行上面的CREATE TABLE语句
```

### 3. 数据备份和恢复
```bash
# PostgreSQL备份
docker exec postgres pg_dump -U embarkx productdb > productdb_backup.sql

# PostgreSQL恢复
docker exec -i postgres psql -U embarkx productdb < productdb_backup.sql

# MongoDB备份
docker exec mongo mongodump --db ecom_user --out /backup

# MongoDB恢复
docker exec mongo mongorestore --db ecom_user /backup/ecom_user
```

## 监控和管理

### 1. 数据库监控
- **pgAdmin**: http://localhost:5050 (PostgreSQL)
- **MongoDB Compass**: 连接 mongodb://localhost:27017
- **RabbitMQ Management**: http://localhost:15672

### 2. 日志查看
```bash
# PostgreSQL日志
docker logs postgres

# MongoDB日志
docker logs mongo

# 应用日志
tail -f logs/product-service.log
tail -f logs/user-service.log
```

### 3. 性能监控
- **Prometheus**: http://localhost:9090
- **Grafana**: http://localhost:3000

## 常见问题

### Q: 如何重置数据库？
A: 
```bash
# 停止应用
docker-compose down

# 删除数据卷
docker volume rm ecom-microservices-main_postgres

# 重新启动
docker-compose up -d
```

### Q: 如何修改数据库密码？
A: 修改 `docker-compose.yml` 中的环境变量，然后重启容器

### Q: 如何添加新的数据库？
A: 
1. 在 `init-multi-db.sql` 中添加 `CREATE DATABASE newdb;`
2. 在配置文件中添加新的数据源配置
3. 重启应用

### Q: 如何优化数据库性能？
A:
- 为常用查询字段添加索引
- 配置连接池参数
- 定期清理日志和临时数据 