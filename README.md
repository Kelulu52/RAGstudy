# 糖心 — 智能糖尿病健康助理

> 本项目为课程「智能糖尿病健康助理」的编码实现与测试成果。

## 项目简介

"糖心"是一个基于前后端分离架构的糖尿病健康管理平台，集成用户管理、健康数据追踪、糖尿病风险预测、血糖趋势预测、AI 智能问答以及百科知识等功能模块，为用户提供一站式的糖尿病预防与健康管理服务。

## 技术栈

### 前端
| 技术 | 版本 | 说明 |
|------|------|------|
| Vue 3 | ^3.5.17 | 渐进式前端框架（Composition API） |
| Vite | ^7.0.0 | 前端构建工具 |
| Vue Router | ^4.5.1 | 路由管理（静态 + 动态路由） |
| Pinia | ^3.0.3 | 状态管理 |
| Element Plus | ^2.10.3 | UI 组件库 |
| Axios | ^1.10.0 | HTTP 请求库 |
| ECharts | ^5.6.0 | 数据可视化图表 |
| Chart.js | ^4.5.0 | 健康趋势折线图 |
| TypeScript | — | 类型安全开发 |

### 后端
| 技术 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 3.5.3 | Java Web 框架 |
| Java | 17 | 运行环境 |
| MyBatis-Plus | 3.5.12 | ORM 持久层框架 |
| MySQL | — | 关系型数据库 |
| Redis | — | 缓存（验证码存储） |
| JWT (jjwt) | 0.11.5 | 身份认证令牌 |
| Knife4j | 4.1.0 | API 接口文档（OpenAPI 3） |
| MinIO | 8.5.17 | 对象存储（头像上传） |
| MapStruct | 1.5.5 | 实体/VO 映射 |
| Lombok | 1.18.30 | 代码简化 |
| EasyCaptcha | 1.6.2 | 图形验证码 |

## 项目结构

```
糖心/
├── Diabetes/                              # 前端项目 (Vue 3 + Vite)
│   ├── src/
│   │   ├── api/                           # 后端 API 接口封装
│   │   │   ├── ai.ts                      # AI 智能问答接口
│   │   │   ├── functionByToken.ts         # 动态路由权限接口
│   │   │   ├── health.ts                  # 健康数据接口
│   │   │   ├── prediction.ts              # 风险预测接口
│   │   │   ├── token.ts                   # Token 校验接口
│   │   │   ├── user.ts                    # 用户信息接口
│   │   │   └── userLogin.ts               # 登录/注册接口
│   │   ├── components/                    # 公共组件
│   │   │   ├── functionMenu.vue           # 左侧功能菜单
│   │   │   ├── LineChart.vue              # 折线图表组件
│   │   │   ├── maintop.vue                # 顶部导航栏
│   │   │   ├── UserDialog.vue             # 用户编辑弹窗
│   │   │   ├── submit.vue                 # 提交按钮组件
│   │   │   └── upload.vue                 # 文件上传组件
│   │   ├── hooks/                         # 自定义 Composition Hooks
│   │   │   ├── useBackgroundMove.ts        # 背景视差动画
│   │   │   └── useMovement.ts             # 元素动画效果
│   │   ├── router/                        # 路由配置
│   │   │   ├── index.ts                   # 静态路由 + 路由守卫
│   │   │   └── dynamicRouter.ts           # 基于角色动态加载路由
│   │   ├── utils/                         # 工具函数
│   │   │   ├── http.ts                    # Axios 实例配置
│   │   │   └── tryCatch.ts               # Promise 封装
│   │   ├── views/                         # 页面视图
│   │   │   ├── home.vue                   # 首页（轮播 + 卡片）
│   │   │   ├── health.vue                 # 健康管理（数据录入 + 图表）
│   │   │   ├── prediction.vue             # 糖尿病风险预测
│   │   │   ├── glucoseprediction.vue      # 血糖趋势预测
│   │   │   ├── ai.vue                     # AI 智能问答助手
│   │   │   ├── encyclopedia.vue           # 糖尿病百科
│   │   │   ├── user.vue                   # 个人中心
│   │   │   └── userManage.vue             # 用户管理（管理员）
│   │   ├── 页面效果/                       # 动画特效组件
│   │   │   ├── particle.vue               # 粒子动画
│   │   │   └── trailing.vue               # 鼠标尾随效果
│   │   ├── login.vue                      # 登录/注册页面
│   │   ├── App.vue                        # 根组件
│   │   ├── MainFrame.vue                  # 主布局框架
│   │   └── main.ts                        # 应用入口
│   ├── public/                            # 静态资源
│   ├── package.json                       # 前端依赖配置
│   ├── vite.config.js                     # Vite 构建配置
│   └── tsconfig.json                      # TypeScript 配置
│
└── DiabetesDetectionProject/              # 后端项目 (Spring Boot)
    ├── src/main/java/.../
    │   ├── config/                        # 配置类
    │   │   ├── Knife4jConfig.java         # API 文档配置
    │   │   ├── MinioConfig.java           # MinIO 对象存储配置
    │   │   └── WebConfig.java             # Web 跨域/拦截器配置
    │   ├── controller/                    # 控制器层
    │   │   ├── LoginController.java       # 登录/注册/验证码
    │   │   ├── UserController.java        # 用户信息 CRUD + 头像上传
    │   │   ├── HealthController.java      # 健康数据存取
    │   │   ├── TokenController.java       # Token 验证
    │   │   └── SystemFunctionController.java # 功能菜单查询
    │   ├── interceptor/                   # 拦截器
    │   │   └── TokenInterceptor.java      # JWT 鉴权拦截器
    │   ├── mapper/                        # 数据访问层
    │   │   ├── UserInfoMapper.java        # 用户信息 Mapper
    │   │   ├── HealthMapper.java          # 健康数据 Mapper
    │   │   ├── SystemFunctionMapper.java  # 功能菜单 Mapper
    │   │   └── MapStructMapper.java       # 实体/VO 映射
    │   ├── pojo/                          # 实体与视图对象
    │   │   ├── entiy/                     # 数据库实体
    │   │   │   ├── UserInfo.java          # 用户表
    │   │   │   ├── UserHealth.java        # 健康数据表
    │   │   │   └── SystemFunction.java    # 功能菜单表
    │   │   └── vo/                        # 视图对象
    │   ├── result/                        # 统一响应封装
    │   │   ├── Result.java                # 通用响应类
    │   │   └── ResultEnum.java            # 响应状态码枚举
    │   ├── service/                       # 业务逻辑层
    │   │   ├── UserService.java           # 用户服务
    │   │   ├── HealthService.java         # 健康服务
    │   │   └── SystemFunctionService.java # 功能菜单服务
    │   ├── utils/                         # 工具类
    │   │   ├── jwtUtil.java               # JWT 令牌工具
    │   │   └── minioUtil.java             # MinIO 操作工具
    │   └── DiabetesDetectionProjectApplication.java # 启动类
    ├── src/main/resources/
    │   └── application.yml                # 应用配置
    └── pom.xml                            # Maven 依赖配置
```

## 核心功能

### 1. 用户认证系统
- 用户名 + 密码 + 图形验证码登录
- JWT Token 身份认证（有效期 30 分钟）
- 基于角色的动态路由加载
- 用户注册与管理员管理

### 2. 健康管理
- 记录体重、身高、血压、血糖、胰岛素等健康指标
- 自动计算 BMI 并评定健康等级
- 血压/血糖状态评估
- 健康数据趋势折线图（ECharts + Chart.js）
- 历史数据表格展示与排序

### 3. 糖尿病风险预测
- 综合评估：年龄、体重、身高、腰围、怀孕次数、血糖、血压、胰岛素
- 家族史分析：父母、兄弟姐妹、祖父母、叔伯姑姨舅患病情况
- 输出患病概率、BMI 指数、遗传系数、风险等级及医疗建议

### 4. 血糖趋势预测
- 饮食记录（食物名称、份量、用餐时间）
- 基于年龄、性别、当前血糖、食物量的预测模型
- 可视化展示未来血糖变化曲线
- 预测结果包含趋势判断与置信度

### 5. AI 智能问答
- 「糖心智能助手」对话界面
- 支持糖尿病防治、饮食、运动、胰岛素、并发症等主题问答
- 关键词智能匹配 + 外部 AI 接口

### 6. 个人中心
- 查看/编辑个人信息
- 头像上传（MinIO 对象存储）
- 个人信息实时更新

### 7. 管理员功能
- 用户列表查看与分页
- 按用户名、角色、状态、注册时间筛选
- 用户新增、编辑、删除、状态切换
- 数据统计看板

## 快速开始

### 环境要求
- **Node.js** ≥ 18（前端）
- **Java** ≥ 17（后端）
- **MySQL** ≥ 8.0
- **Redis** ≥ 6.0
- **MinIO**（可选，用于头像存储）

### 后端启动

```bash
cd DiabetesDetectionProject

# 1. 修改数据库连接配置
# 编辑 src/main/resources/application.yml
# - spring.datasource.url / username / password
# - spring.data.redis.host / port
# - minio.url / accessKey / secretKey / bucketName

# 2. 初始化数据库（创建 diabetes 数据库及相应表）

# 3. 启动后端服务
mvn spring-boot:run
```

后端默认运行在 `http://localhost:8080`，API 文档访问 `http://localhost:8080/doc.html`。

### 前端启动

```bash
cd Diabetes

# 1. 安装依赖
npm install

# 2. 启动开发服务器
npm run dev

# 3. 构建生产版本
npm run build
```

前端默认运行在 `http://localhost:5173`。

## API 接口概览

| 模块 | 路径 | 说明 |
|------|------|------|
| 登录管理 | `/login` | 登录、注册、获取验证码 |
| 令牌验证 | `/token` | JWT Token 有效性校验 |
| 用户管理 | `/user` | 用户信息查询/更新、头像上传、管理员 CRUD |
| 健康管理 | `/health` | 健康数据存储/查询 |
| 功能菜单 | `/function` | 根据角色获取可用功能列表 |

## 数据库设计

核心数据表：
- **user_info** — 用户基本信息（ID、用户名、密码、角色、真实姓名、生日、性别、职业、头像、状态）
- **user_health** — 健康数据记录（用户 ID、体重、身高、血压、血糖、胰岛素、创建时间）
- **system_function** — 功能菜单配置（功能名称、路由路径、关联角色）

所有表均支持逻辑删除（`is_deleted` 字段）。
