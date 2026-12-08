# 中州养老系统：多节点部署与 AI 运维实践

一个基于 Spring Boot、Vue 和 MySQL 的养老管理平台实践项目。项目重点不是重新开发业务功能，而是完整梳理一个前后端分离系统在多节点 Linux 环境中的部署、反向代理、对象存储、大模型接入、GPU 推理服务和云监控告警。

> 本项目基于 RuoYi-Vue 3.8.8 扩展，后端和前端源代码均已保留。

![中州养老登录页](docs/images/zzyl-login-clean.png)

## 项目组成

- 管理后台：老人入住、退住、服务记录、健康管理和 AI 体检报告分析。
- 家属端：老人信息、缴费、订单和智能客服。
- 部署与运维：多节点 Linux、MySQL、Redis、Nginx、Docker、云监控及告警。
- AI 服务：百度千帆大模型接口，以及 ChatGLM-6B 私有化推理服务。

## 技术栈

| 分类 | 技术 |
| --- | --- |
| 后端 | Java 11、Spring Boot 2.5、Spring Security、JWT、MyBatis-Plus |
| 前端 | Vue 2、Element UI、Vue CLI、ECharts |
| 数据 | MySQL、Redis |
| Web | Nginx |
| 容器 | Docker、Docker Compose、K3s（扩展实践） |
| 云服务 | 阿里云 ECS、OSS、云监控 |
| AI | 百度千帆、ChatGLM-6B、CUDA |

## 架构

```mermaid
flowchart LR
    User[浏览器 / 小程序] --> Nginx
    Nginx -->|静态资源| Frontend[Vue dist]
    Nginx -->|/prod-api 反向代理| Backend[Spring Boot :9000]
    Backend --> MySQL[(MySQL)]
    Backend --> Redis[(Redis)]
    Backend --> OSS[阿里云 OSS]
    Backend --> Qianfan[百度千帆]
    User -.智能客服.-> GLM[ChatGLM-6B API]
    OSS --> Reports[体检报告存储]
    Monitor[阿里云云监控] --> Alerts[CPU / 内存 / 磁盘告警]
```

课程资料中的三节点规划：

- 节点一：MySQL、Redis。
- 节点二：Spring Boot 后端 JAR。
- 节点三：Nginx 前端与反向代理。
- 独立 GPU 节点：CUDA、ChatGLM-6B 推理 API。

## 仓库结构

```text
.
├── zzyl-admin/                 # Spring Boot 启动模块
├── zzyl-common/                # 公共组件、AI 与工具类
├── zzyl-framework/             # 安全、拦截器、框架配置
├── zzyl-system/                # 系统管理模块
├── zzyl-nursing-platform/      # 养老业务模块
├── zzyl-oss/                   # 阿里云 OSS 集成
├── zzyl-quartz/                # 定时任务
├── zzyl-generator/             # 代码生成
├── zzyl-ui/                    # Vue 管理后台
├── sql/ry-zzyl.sql            # 数据库结构与演示数据
├── ops/nginx/nginx.conf        # Nginx 示例配置
├── ops/monitoring/             # 监控和故障演练资料
├── ops/ai/                     # ChatGLM 部署说明
└── docs/                       # 架构、部署与安全说明
```

## 环境要求

- JDK 11
- Maven 3.8+
- Node.js 16.x 或兼容 Node 18.x
- MySQL 8.x（推荐）
- Redis 6+
- Nginx 1.20+

RuoYi 前端使用 Vue CLI 4/Webpack 4，建议使用 Node 16。若使用 Node 18，构建时可能需要：

```bash
export NODE_OPTIONS=--openssl-legacy-provider
```

## 配置

敏感配置通过环境变量注入。参考 [.env.example](.env.example)，在运行环境中设置：

```bash
export MYSQL_HOST=127.0.0.1
export MYSQL_PORT=3306
export MYSQL_USERNAME=root
export MYSQL_PASSWORD='change-me'
export REDIS_HOST=127.0.0.1
export REDIS_PASSWORD='change-me'
export JWT_SECRET='replace-with-a-long-random-secret'
```

OSS 和百度千帆配置同样必须通过环境变量提供。仓库中不保存真实 AccessKey、SecretKey 或服务器密码。

## 启动步骤

### 1. 导入数据库

```bash
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS \`ry-zzyl\` \
  DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;"
mysql -u root -p ry-zzyl < sql/ry-zzyl.sql
```

### 2. 构建后端

```bash
mvn clean package -DskipTests
java -jar zzyl-admin/target/zzyl-admin.jar --spring.profiles.active=prod
```

### 3. 构建并部署前端

```bash
cd zzyl-ui
npm install
npm run build:prod
```

将 `dist` 目录部署到 Nginx 的静态目录，并修改 [ops/nginx/nginx.conf](ops/nginx/nginx.conf) 中的后端地址。

## 运维实践

- 多节点规划与基础环境初始化
- MySQL 数据导入、Redis 缓存和后端服务启动
- Nginx 静态托管、反向代理和跨域处理
- 阿里云 OSS 文件存储和百度千帆大模型接入
- CUDA、Anaconda、ChatGLM-6B 推理服务部署
- 阿里云云监控指标、报警联系人和分级告警
- CPU 高负载、内存耗尽和磁盘空间不足的排查

详细说明见：

- [架构说明](docs/architecture.md)
- [部署说明](docs/deployment.md)
- [监控与排障](ops/monitoring/README.md)
- [ChatGLM-6B 服务](ops/ai/README.md)
- [安全与凭据管理](SECURITY.md)

## 演示账号

数据库脚本包含 RuoYi 默认演示数据。首次登录后请立即修改默认密码，并删除不需要的演示用户。

## 来源与许可

后端框架来源：[RuoYi-Vue](https://gitee.com/y_project/RuoYi-Vue)，项目保留其 MIT `LICENSE`。

ChatGLM-6B 属于独立第三方项目，仓库只提供部署说明和官方项目链接，不复刻模型权重。使用或分发前请阅读其 `MODEL_LICENSE`。
