# ChatGLM-6B 私有化服务

本项目保留了调用百度千帆大模型的后端代码，并将智能客服的私有化模型作为独立服务部署。

## 参考环境

- Linux GPU 服务器
- NVIDIA 显卡，建议显存 8 GB 以上
- 内存 8 GB 以上
- CPU 4 核以上
- 磁盘 40 GB 以上
- CUDA 12.x
- Anaconda / Python 3.10

## 部署流程

1. 安装 NVIDIA 驱动和 CUDA。
2. 安装 Anaconda 并创建 Python 3.10 环境。
3. 从 ChatGLM-6B 官方仓库获取代码和模型文件。
4. 安装 `requirements.txt` 依赖。
5. 配置模型路径。
6. 启动 `api.py`，默认监听 `8000` 端口。
7. 仅向应用节点开放该端口，并通过安全组限制来源。

## 说明

模型权重体积较大，且受 ChatGLM-6B `MODEL_LICENSE` 约束，因此仓库不直接附带模型文件或第三方模型源码。

官方项目：<https://github.com/THUDM/ChatGLM-6B>
