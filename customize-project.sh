#!/bin/bash

# 微服务项目自定义脚本
# 使用方法: ./customize-project.sh "你的新包名" "你的项目名"

if [ $# -ne 2 ]; then
    echo "使用方法: $0 <新包名> <项目名>"
    echo "示例: $0 com.mycompany.myproject myproject"
    exit 1
fi

NEW_PACKAGE=$1
PROJECT_NAME=$2
OLD_PACKAGE="com.ecommerce"

echo "开始自定义项目..."
echo "新包名: $NEW_PACKAGE"
echo "项目名: $PROJECT_NAME"
echo "原包名: $OLD_PACKAGE"

# 创建备份
echo "创建项目备份..."
cp -r . ../${PROJECT_NAME}-backup

# 修改所有Java文件的包名
echo "修改Java文件包名..."
find . -name "*.java" -type f -exec sed -i '' "s/$OLD_PACKAGE/$NEW_PACKAGE/g" {} \;

# 修改pom.xml文件
echo "修改pom.xml文件..."
find . -name "pom.xml" -type f -exec sed -i '' "s/com.ecommerce/$NEW_PACKAGE/g" {} \;
find . -name "pom.xml" -type f -exec sed -i '' "s/ecommerce/$PROJECT_NAME/g" {} \;

# 修改application.yml文件
echo "修改配置文件..."
find . -name "*.yml" -type f -exec sed -i '' "s/ecommerce/$PROJECT_NAME/g" {} \;
find . -name "*.properties" -type f -exec sed -i '' "s/ecommerce/$PROJECT_NAME/g" {} \;

# 修改Docker相关文件
echo "修改Docker配置..."
find . -name "docker-compose.yml" -type f -exec sed -i '' "s/dcode007/your-docker-username/g" {} \;
find . -name "Dockerfile" -type f -exec sed -i '' "s/ecommerce/$PROJECT_NAME/g" {} \;

# 重命名目录结构
echo "重命名目录结构..."
for dir in gateway user product order notification eureka configserver; do
    if [ -d "$dir" ]; then
        # 重命名Java包目录
        find "$dir" -type d -path "*/com/ecommerce/*" | while read -r path; do
            new_path=$(echo "$path" | sed "s/com\/ecommerce/${NEW_PACKAGE//./\/}/g")
            mkdir -p "$(dirname "$new_path")"
            mv "$path" "$new_path"
        done
    fi
done

echo "项目自定义完成！"
echo "请检查以下文件并手动调整："
echo "1. 数据库配置 (application.yml)"
echo "2. Docker镜像名称"
echo "3. 服务端口配置"
echo "4. 业务逻辑代码" 