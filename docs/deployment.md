# 部署说明

## 1. 初始化服务器

建议使用至少三台独立节点，分别承担数据、应用和 Web 服务。生产环境应关闭不需要的服务，并使用安全组限制端口访问。

## 2. 数据节点

### MySQL

```bash
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS \`ry-zzyl\` \
  DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;"
mysql -u root -p ry-zzyl < sql/ry-zzyl.sql
```

### Redis

配置监听地址、访问密码和持久化策略，不要将 `6379` 直接暴露到公网。

## 3. 应用节点

安装 JDK 11 和 Maven 后构建：

```bash
mvn clean package -DskipTests
```

通过环境变量提供数据库、Redis、OSS、千帆和 JWT 配置，然后启动：

```bash
java -jar zzyl-admin/target/zzyl-admin.jar \
  --spring.profiles.active=prod
```

后端默认生产端口为 `9000`。

也可以使用 `zzyl-admin/Dockerfile` 构建镜像。注意 Dockerfile 期望将构建产物命名为 `zzyl-admin.jar`。

## 4. Web 节点

```bash
cd zzyl-ui
npm install
npm run build:prod
```

将 `dist` 上传到 `/var/www/dist`，然后使用 [ops/nginx/nginx.conf](../ops/nginx/nginx.conf) 作为基础配置。

需要修改的核心项：

- `root /var/www/dist;`
- `proxy_pass http://BACKEND_HOST:9000/;`

修改后检查配置并重载：

```bash
nginx -t
nginx -s reload
```

## 5. 启动顺序

1. MySQL 和 Redis。
2. Spring Boot 后端。
3. ChatGLM 服务（如启用）。
4. Nginx 和 Vue 前端。
5. 云监控和告警规则。

## 6. 验证

```bash
curl -I http://WEB_NODE/
curl -I http://WEB_NODE/prod-api/
```

同时检查后端健康状态、登录接口、数据库连接、Redis 连接、OSS 上传和千帆接口调用。
