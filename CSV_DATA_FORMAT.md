# CSV商品数据格式说明

## 文件位置
将你的CSV文件放在：`product/src/main/resources/data/products.csv`

## 必需字段

### 1. name (商品名称)
- **类型**: 字符串
- **必需**: ✅ 是
- **说明**: 商品的显示名称
- **示例**: "iPhone 16 Pro"

### 2. description (商品描述)
- **类型**: 字符串  
- **必需**: ✅ 是
- **说明**: 商品的详细描述
- **示例**: "Latest iPhone with amazing features and advanced camera system"

### 3. price (价格)
- **类型**: 数字 (支持小数)
- **必需**: ✅ 是
- **说明**: 商品价格，使用小数点分隔
- **示例**: 1099.99

### 4. stockQuantity (库存数量)
- **类型**: 整数
- **必需**: ✅ 是
- **说明**: 商品库存数量
- **示例**: 50

### 5. category (商品分类)
- **类型**: 字符串
- **必需**: ✅ 是
- **说明**: 商品所属分类
- **示例**: "Electronics", "Sports", "Home & Kitchen"

### 6. imageUrl (图片URL)
- **类型**: 字符串
- **必需**: ❌ 否
- **说明**: 商品图片的URL地址，如果为空会使用默认图片
- **示例**: "https://placehold.co/600x400"

## CSV格式要求

### 1. 文件结构
```csv
name,description,price,stockQuantity,category,imageUrl
"商品名称","商品描述",价格,库存数量,"分类","图片URL"
```

### 2. 数据格式规则
- **标题行**: 第一行必须是字段名
- **分隔符**: 使用逗号(,)分隔字段
- **引号**: 包含逗号的文本必须用双引号包围
- **编码**: 使用UTF-8编码

### 3. 示例数据
```csv
name,description,price,stockQuantity,category,imageUrl
"iPhone 16 Pro","Latest iPhone with amazing features",1099.99,50,"Electronics","https://example.com/iphone.jpg"
"MacBook Pro","Powerful laptop for professionals",1999.99,30,"Electronics",""
"Nike Shoes","Comfortable running shoes",129.99,100,"Sports","https://example.com/nike.jpg"
```

## 数据验证规则

### 价格 (price)
- 必须是正数
- 支持小数点后2位
- 范围: 0.01 - 999999.99

### 库存数量 (stockQuantity)
- 必须是正整数
- 范围: 0 - 999999

### 商品名称 (name)
- 不能为空
- 最大长度: 255字符

### 商品描述 (description)
- 不能为空
- 最大长度: 1000字符

### 分类 (category)
- 不能为空
- 建议使用标准分类名称

## 常见问题

### Q: 如何处理包含逗号的文本？
A: 用双引号包围整个字段
```csv
"Apple, Inc. iPhone","This product, from Apple, is amazing",999.99,50,"Electronics"
```

### Q: 如何处理包含换行的描述？
A: 用双引号包围，换行符会被保留
```csv
"Product Name","This is a long description
with multiple lines",99.99,10,"Category"
```

### Q: 图片URL为空怎么办？
A: 系统会自动使用默认图片 "https://placehold.co/600x400"

### Q: 如何批量导入大量数据？
A: 确保CSV文件格式正确，系统会在启动时自动导入

## 导入流程

1. 准备CSV文件，确保格式正确
2. 将文件放在 `product/src/main/resources/data/products.csv`
3. 启动应用，系统会自动导入数据
4. 检查日志确认导入成功

## 错误处理

如果导入失败，检查：
- CSV文件格式是否正确
- 必需字段是否完整
- 数据类型是否正确
- 文件编码是否为UTF-8 