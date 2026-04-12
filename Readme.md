# IoT Android 项目蓝图

本项目是一个基于 **MVVM + Clean Architecture** 的物联网监控 Android 应用，主要特性包括：

- **MQTT** 远程数据通信
- **Room** 本地数据持久化
- **Hilt** 依赖注入
- **JNI / C++** 实现高性能 CRC 校验
- **前台服务** 保证后台连接保活

## 项目目录树


## 分层职责说明

### 1. 依赖注入 (`di/`)
- 使用 Hilt 提供 `MqttClientManager`、`SensorRepository` 等单例
- `NetworkModule` 负责 MQTT 连接配置（Broker 地址、超时等）

### 2. 数据层 (`data/`)
- **本地**：Room 数据库存储历史数据或离线缓存
- **远程**：封装 MQTT 客户端，实现连接、订阅、消息接收
- **协议解析**：JNI 调用 C++ CRC32 算法，保证二进制协议解析性能
- **仓库**：实现 `SensorRepository` 接口，协调本地/远程数据源

### 3. 领域层 (`domain/`)
- 纯 Kotlin 模块，无 Android 依赖
- 定义业务实体 (`model/`)、仓库接口 (`repository/`) 和用例 (`usecase/`)
- 用例封装单一业务逻辑（如获取实时数据、发送控制指令）

### 4. 界面层 (`ui/`)
- 采用 MVVM 模式，`ViewModel` 通过 UseCase 与领域层交互
- `DashboardFragment` 展示传感器实时数据，`SettingsFragment` 配置 MQTT 参数

### 5. 原生层 (`cpp/`)
- 实现高性能 CRC-32 校验，用于验证设备上传的数据包完整性
- 通过 JNI 暴露 `calculateCrc32(ByteArray)` 方法供 Kotlin 调用

### 6. 前台服务 (`IotMonitorService.kt`)
- 保持 MQTT 客户端在后台运行，避免被系统杀死
- 监听网络变化，实现自动重连

## 技术栈

| 组件            | 技术选型                     |
|----------------|-----------------------------|
| 语言            | Kotlin + C++ (JNI)          |
| 架构            | MVVM + Clean Architecture   |
| 依赖注入        | Dagger Hilt                 |
| 异步处理        | Kotlin Coroutines + Flow    |
| 数据库          | Room                        |
| MQTT 客户端     | Eclipse Paho Android 服务   |
| 原生编译        | CMake + NDK                 |
| 测试            | JUnit, MockK, Espresso      |

## 构建与运行

1. 在 `local.properties` 中配置 NDK 路径（如需使用 C++ 代码）
2. 在 `Settings` 界面填写 MQTT Broker 地址（如 `tcp://192.168.1.100:1883`）
3. 运行应用，观察仪表盘实时数据更新

## 注意事项

- 需要添加 `android.permission.FOREGROUND_SERVICE` 权限
- 确保设备与 MQTT Broker 网络连通
- 协议解析依赖 C++ 库，若修改了 `crc32.c` 需重新编译 NDK

---

*该文档由项目结构自动生成，实际代码以源码为准。*