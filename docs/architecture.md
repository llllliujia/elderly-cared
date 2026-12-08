# 系统架构

## 业务结构

中州养老项目包含管理后台和家属端。管理后台供养老院员工使用，涵盖入住、退住、服务记录和 AI 体检报告分析；家属端提供老人信息、缴费、订单和智能客服。

## 部署拓扑

```mermaid
flowchart TB
    Browser[浏览器] --> Nginx[Nginx :80]
    MiniApp[小程序] --> Nginx
    Nginx --> Static[Vue 静态资源]
    Nginx -->|/prod-api| App[Spring Boot :9000]
    App --> DB[(MySQL :3306)]
    App --> Cache[(Redis :6379)]
    App --> OSS[阿里云 OSS]
    App --> Qianfan[百度千帆 API]
    Chat[ChatGLM-6B API :8000] --> GPU[GPU 推理节点]
```

课程材料中的节点规划：

1. 数据节点：MySQL、Redis。
2. 应用节点：Spring Boot JAR。
3. Web 节点：Nginx 与 Vue `dist`。
4. GPU 节点：CUDA、Anaconda、ChatGLM-6B。

## 关键流程

### 管理后台

1. 浏览器访问 Nginx。
2. Nginx 返回 Vue 单页应用。
3. 前端调用 `/prod-api/`。
4. Nginx 将 API 请求代理到 Spring Boot 的 `9000` 端口。
5. 后端使用 MySQL 持久化业务数据，使用 Redis 保存会话和缓存。

### AI 体检报告

后端通过百度千帆 API 进行报告分析。相关配置由 `BAIDU_ACCESS_KEY`、`BAIDU_SECRET_KEY` 和 `BAIDU_QIANFAN_MODEL` 注入。

### 私有化智能客服

ChatGLM-6B 部署在独立 GPU 节点，通过 FastAPI 或官方 API 脚本提供 `8000` 端口服务。模型权重和模型许可证由部署者单独获取。
