# 大余 · 我的家乡（个人网站系统）

《Web 技术开发》期末项目 —— 以江西省赣州市大余县为主题的个人网站，包含前台展示网站、后台数据管理子系统和 MySQL 数据库。

## 一、技术栈

| 层次 | 技术 |
| --- | --- |
| 前端 | Vue 3 + Vite + Vue Router + Element Plus + Axios + ECharts |
| 后端 | Spring Boot 3.3.5 + MyBatis-Plus 3.5.7 + JWT + BCrypt |
| 数据库 | MySQL 8.0（14 张业务表） |
| 构建 | Maven 3.9 / npm |

## 二、目录结构

```
Qimou_work
├─ database/                 数据库脚本
│  ├─ schema.sql             建库建表脚本（14 张表）
│  └─ data.sql               示例数据（大余县主题）
├─ dayu-backend/             Spring Boot 后端
│  ├─ pom.xml
│  └─ src/main/java/com/dayu/site
│     ├─ controller/         接口层（前台 / 后台 / 登录 / 上传 / 统计）
│     ├─ service/            业务层
│     ├─ mapper/             MyBatis-Plus Mapper
│     ├─ entity/             实体类（与数据表一一对应）
│     ├─ security/           JWT 工具与后台鉴权拦截器
│     ├─ config/             MyBatis-Plus、跨域、静态资源、密码加密配置
│     ├─ dto/                登录 / 注册参数
│     └─ common/             统一响应、异常处理
├─ dayu-web/                 Vue3 前端
│  ├─ public/images/         网站配图（SVG，离线可用）
│  ├─ scripts/               配图生成脚本
│  └─ src
│     ├─ api/                axios 封装与所有接口定义
│     ├─ views/front/        前台 12 个页面
│     ├─ views/admin/        后台登录、仪表盘、通用 CRUD 页面
│     ├─ admin/resources.js  后台 14 个数据表的字段 / 列表配置
│     ├─ components/         头部、页脚、轮播页头、图片上传等组件
│     └─ router/             路由与后台登录守卫
└─ docs/
   └─ 开发文档.md            系统开发文档（需求、设计、接口、部署、测试）
```

## 三、快速启动

### 1. 初始化数据库

```bash
cd database
mysql -uroot -p --default-character-set=utf8mb4 -e "source schema.sql"
mysql -uroot -p --default-character-set=utf8mb4 -e "source data.sql"
```

> 脚本会创建数据库 `dayu_site`。

### 2. 修改数据库连接

编辑 `dayu-backend/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dayu_site?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true
    username: root
    password: 你的数据库密码
```

### 3. 启动后端（端口 8080）

```bash
cd dayu-backend
mvn spring-boot:run
# 若本机没有安装 Maven，可直接使用自带的 Maven Wrapper：
# Windows: mvnw.cmd spring-boot:run
# macOS / Linux: ./mvnw spring-boot:run
```

### 4. 启动前端（端口 5173）

```bash
cd dayu-web
npm install
npm run dev
# 如提示 vite 命令不可用，可执行：npx vite
```

浏览器访问 <http://localhost:5173>。

## 四、默认账号

| 角色 | 地址 | 账号 | 密码 |
| --- | --- | --- | --- |
| 后台管理员 | <http://localhost:5173/admin/login> | admin | 123456 |
| 前台用户 | <http://localhost:5173/login> | liyuan | 123456 |

## 五、功能一览

**前台**
首页轮播 / 家乡概况 / 家乡资讯（分类 + 搜索 + 详情阅读量）/ 寻味大余 / 山水大余（图集）/ 人文大余 / 家乡名人 / 我的母校 / 关于我与兴趣爱好 / 留言板 / 用户登录注册。

**后台**
管理员登录（JWT）/ 数据概览（统计卡片 + 饼图 / 柱状图 / 折线图）/ 14 张数据表的增删查改、关键词搜索、分页、批量删除 / 图片上传 / 留言回复 / 站点配置管理。

## 六、说明

- 网站配图由 `dayu-web/scripts/generate-images.mjs` 生成，均为本地 SVG，不依赖外网。
- 示例数据中部分历史与新闻内容为课程作业整理，仅用于学习交流。
- 详细设计请阅读 [开发文档](docs/开发文档.md)。
