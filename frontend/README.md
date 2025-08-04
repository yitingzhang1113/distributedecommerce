# E-Commerce Admin Frontend

这是一个基于React的电商管理后台前端应用，用于管理商品、用户和订单。

## 🎯 功能特性

### 📊 仪表板
- 系统概览统计
- 快速操作入口
- 系统状态监控

### 📦 商品管理
- 商品列表展示
- 添加/编辑/删除商品
- 库存管理
- 分类管理

### 👥 用户管理
- 用户列表
- 用户详情查看
- 权限管理

### 📋 订单管理
- 订单列表
- 订单状态管理
- 发货管理

## 🛠️ 技术栈

- **React 18** - 前端框架
- **React Router** - 路由管理
- **React Bootstrap** - UI组件库
- **Axios** - HTTP客户端
- **Bootstrap 5** - CSS框架

## 🚀 快速开始

### 1. 安装依赖
```bash
cd frontend
npm install
```

### 2. 启动开发服务器
```bash
npm start
```

应用将在 http://localhost:3000 启动

### 3. 构建生产版本
```bash
npm run build
```

## 📁 项目结构

```
frontend/
├── public/
│   └── index.html
├── src/
│   ├── components/
│   │   ├── Home.js          # 首页仪表板
│   │   ├── ProductList.js   # 商品管理
│   │   ├── UserList.js      # 用户管理
│   │   ├── OrderList.js     # 订单管理
│   │   └── ProductDetail.js # 商品详情
│   ├── App.js              # 主应用组件
│   ├── index.js            # 应用入口
│   └── App.css             # 样式文件
├── package.json
└── README.md
```

## 🔧 配置

### API配置
前端默认连接到 `http://localhost:8080` (API Gateway)
如需修改，请编辑 `package.json` 中的 `proxy` 字段：

```json
{
  "proxy": "http://localhost:8080"
}
```

### 环境变量
创建 `.env` 文件来配置环境变量：

```env
REACT_APP_API_URL=http://localhost:8080
REACT_APP_TITLE=E-Commerce Admin
```

## 📱 响应式设计

应用采用响应式设计，支持：
- 桌面端 (≥1200px)
- 平板端 (768px - 1199px)
- 移动端 (<768px)

## 🔐 认证

当前版本为演示版本，未实现完整的认证功能。
如需添加认证，建议集成：
- Keycloak
- JWT Token
- OAuth2

## 🎨 自定义主题

可以通过修改 `src/App.css` 来自定义样式：

```css
:root {
  --primary-color: #007bff;
  --secondary-color: #6c757d;
  --success-color: #28a745;
  --danger-color: #dc3545;
}
```

## 📊 数据流

```
Frontend (React) 
    ↓ HTTP Requests
API Gateway (Port 8080)
    ↓ Route to Services
Microservices
    ↓ Database Operations
PostgreSQL / MongoDB
```

## 🚀 部署

### Docker部署
```bash
# 构建镜像
docker build -t ecommerce-frontend .

# 运行容器
docker run -p 3000:3000 ecommerce-frontend
```

### 静态文件部署
```bash
# 构建
npm run build

# 部署到Nginx
cp -r build/* /var/www/html/
```

## 🔍 开发指南

### 添加新页面
1. 在 `src/components/` 创建新组件
2. 在 `src/App.js` 添加路由
3. 在导航栏添加链接

### 添加新API调用
1. 在组件中使用 `axios`
2. 处理加载状态和错误
3. 更新本地状态

### 样式修改
1. 使用Bootstrap类名
2. 自定义CSS在 `App.css`
3. 使用React Bootstrap组件

## 📝 注意事项

1. **CORS配置**: 确保后端API允许前端域名访问
2. **API版本**: 前端调用的是v1版本的API
3. **错误处理**: 所有API调用都包含错误处理
4. **加载状态**: 使用loading状态提升用户体验

## 🤝 贡献

1. Fork项目
2. 创建功能分支
3. 提交更改
4. 推送到分支
5. 创建Pull Request

## �� 许可证

MIT License 