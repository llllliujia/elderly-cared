# 安全说明

## 必须更换的凭据

原始配置和课程截图中出现过真实测试环境的数据库密码、Redis 密码、阿里云 OSS AccessKey、百度千帆 SecretKey 和 JWT 密钥。这些值已经不在本仓库中，但仍建议立即到对应平台轮换或删除旧凭据。

## 启动前检查

1. 使用 `.env.example` 创建自己的运行环境变量。
2. 使用长度足够且随机的 `JWT_SECRET`。
3. 不要复用数据库、Redis、Druid 控制台和其他服务的密码。
4. 生产环境关闭 Druid 公网访问和 Swagger。
5. 限制 MySQL、Redis 和 SSH 的安全组来源地址。
6. 删除默认演示用户，并修改默认管理员密码。
7. 不要把真实 `.env`、私钥、云服务 AccessKey 或服务器登录信息提交到 Git。

## 公网展示

如仅用于面试演示，建议：

- 使用 Cloudflare Quick Tunnel 或类似临时 HTTPS 隧道。
- 不开放 MySQL 和 Redis 端口。
- 为演示账号设置独立强密码。
- 演示结束后立即关闭隧道并轮换临时凭据。
