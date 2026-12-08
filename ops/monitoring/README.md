# 监控与告警实践

## 监控对象

- ECS CPU 使用率和负载
- 内存使用率
- 磁盘使用率和 inode
- 网络流量和连接状态
- Spring Boot 进程存活状态
- MySQL、Redis 可用性
- GPU 节点显存、利用率和温度

## 阿里云云监控

1. 开通云监控并安装云监控插件。
2. 配置报警联系人。
3. 配置报警联系组。
4. 为 CPU、内存、磁盘和网络设置分级阈值。
5. 验证通知链路并保留一次测试告警记录。

## 故障演练

`cpu_test.sh` 会启动多个 `yes` 进程制造 CPU 负载，只应在测试环境使用：

```bash
chmod +x cpu_test.sh
./cpu_test.sh
```

观察告警触发后按 `Ctrl+C` 停止；如进程仍在运行：

```bash
pkill yes
```

## 常用排查命令

```bash
top
free -m
df -h
du -sh /path/to/directory
ss -lntp
journalctl -u SERVICE_NAME -n 200
```
