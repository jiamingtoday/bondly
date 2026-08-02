# Bondly（伴伴）

> 记录关系，也遇见同频的人。

这是 Bondly 的单仓库：Android 原生客户端、Go API 服务和共享 API 协议放在一起，彼此可独立构建与发布。

## 目录

```text
bondly/
├── android/       Android 客户端（Kotlin + Jetpack Compose）
├── server/        API 服务（Go 标准库 HTTP，模块化单体）
├── contracts/     前后端共享 API 协议
└── docs/          架构与产品研发文档
```

## 本地启动

后端需要 Go 1.20+：

```bash
cd server
go test ./...
go run ./cmd/api
```

服务默认监听 `http://localhost:8080`，健康检查为 `GET /healthz`。

Android 项目使用 Kotlin + Compose。用 Android Studio 打开 `android/` 目录，安装匹配的 JDK 和 Android SDK 后即可同步并运行。

## MVP 架构原则

- Android 本地优先：草稿、隐私设置和卡片预览可在端侧完成。
- 后端只保存用户确认提交的数据；照片通过后端签发的上传凭证直传对象存储。
- AI 调用只由后端发起，Provider API Key 不进入客户端或 Git 仓库。
- 首张纪念卡由模板和规则生成；AI 只用于照片回忆与周回忆的可编辑文案草稿。

详见 [架构说明](docs/architecture.md)。
