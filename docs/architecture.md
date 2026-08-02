# Bondly MVP 技术架构

## 技术选型

| 层 | 选择 | 说明 |
| --- | --- | --- |
| Android | Kotlin、Jetpack Compose、ViewModel、Repository | 单 Activity、单向数据流；页面状态和数据来源分离。 |
| API | Go、`net/http` | 先做模块化单体；保持零第三方依赖，后续按需引入路由、鉴权或 ORM。 |
| 数据 | PostgreSQL（接入时） | 用户、关系档案、回忆、卡片、分享链接与授权记录。 |
| 媒体 | 对象存储（接入时） | 原图默认不上传；用户确认后上传必要的缩略图或分享成品。 |
| AI | 后端 AI Gateway（接入时） | 统一鉴权、脱敏、限流、审计和 Provider 切换。 |

## 运行结构

```text
Android App ── HTTPS ──> Go API
     │                       ├── PostgreSQL
     │                       ├── Object Storage
     │                       ├── Scheduler / Worker
     │                       └── AI Provider
     └── Android Photo Picker
```

首版只部署一个 Go 服务。认证、关系档案、回忆、卡片、分享、通知和 AI 网关作为服务内部模块存在；当实际流量或团队边界证明有必要时再拆分。

## AI 调用边界

卡片分为两种：首张纪念卡和纪念日卡由客户端模板、日期和短句库确定性渲染，不需要 AI；照片回忆和本周回忆由服务端生成可编辑文案草稿。客户端只把用户明确确认的数据提交给后端。API Key 只保存在部署环境的密钥管理中，服务端调用模型后返回结果；绝不把 Key 放进 APK、`.properties` 或仓库。
