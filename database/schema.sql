-- =============================================================
-- 个人网站系统（我的家乡·江西大余）数据库结构
-- 数据库：MySQL 8.0  字符集：utf8mb4
-- 课程：《Web 技术开发》期末项目
-- =============================================================

DROP DATABASE IF EXISTS dayu_site;
CREATE DATABASE dayu_site DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE dayu_site;

-- -------------------------------------------------------------
-- 1. 管理员信息表
-- -------------------------------------------------------------
CREATE TABLE admin (
  id              BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  username        VARCHAR(50)  NOT NULL COMMENT '登录账号',
  password        VARCHAR(100) NOT NULL COMMENT '登录密码（BCrypt 加密）',
  nickname        VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
  avatar          VARCHAR(255) DEFAULT NULL COMMENT '头像地址',
  role            VARCHAR(20)  NOT NULL DEFAULT 'ADMIN' COMMENT '角色：ADMIN/EDITOR',
  status          TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1启用 0禁用',
  last_login_time DATETIME     DEFAULT NULL COMMENT '最后登录时间',
  created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (id),
  UNIQUE KEY uk_admin_username (username)
) ENGINE = InnoDB COMMENT = '管理员信息表';

-- -------------------------------------------------------------
-- 2. 用户信息表（前台注册用户）
-- -------------------------------------------------------------
CREATE TABLE `user` (
  id         BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  username   VARCHAR(50)  NOT NULL COMMENT '登录账号',
  password   VARCHAR(100) NOT NULL COMMENT '登录密码（BCrypt 加密）',
  nickname   VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
  avatar     VARCHAR(255) DEFAULT NULL COMMENT '头像',
  email      VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  phone      VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
  status     TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1正常 0禁用',
  created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
  PRIMARY KEY (id),
  UNIQUE KEY uk_user_username (username)
) ENGINE = InnoDB COMMENT = '用户信息表';

-- -------------------------------------------------------------
-- 3. 首页轮播图信息表
-- -------------------------------------------------------------
CREATE TABLE banner (
  id         BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  title      VARCHAR(100) NOT NULL COMMENT '标题',
  subtitle   VARCHAR(200) DEFAULT NULL COMMENT '副标题',
  image_url  VARCHAR(1000) NOT NULL COMMENT '图片地址',
  link_url   VARCHAR(255) DEFAULT NULL COMMENT '跳转地址',
  sort_order INT          NOT NULL DEFAULT 0 COMMENT '排序值（越小越前）',
  status     TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1显示 0隐藏',
  created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE = InnoDB COMMENT = '首页轮播图信息表';

-- -------------------------------------------------------------
-- 4. 家乡基本信息表（单条记录）
-- -------------------------------------------------------------
CREATE TABLE hometown_profile (
  id            BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  name          VARCHAR(50)  NOT NULL COMMENT '家乡名称',
  english_name  VARCHAR(100) DEFAULT NULL COMMENT '英文名称',
  slogan        VARCHAR(200) DEFAULT NULL COMMENT '宣传语',
  cover_url     VARCHAR(1000) DEFAULT NULL COMMENT '封面图片',
  area          VARCHAR(50)  DEFAULT NULL COMMENT '面积',
  population    VARCHAR(50)  DEFAULT NULL COMMENT '人口',
  location      VARCHAR(255) DEFAULT NULL COMMENT '地理位置',
  history       TEXT         COMMENT '历史沿革',
  geography     TEXT         COMMENT '地理环境',
  economy       TEXT         COMMENT '经济发展',
  education     TEXT         COMMENT '教育事业',
  culture_intro TEXT         COMMENT '人文特色',
  honor         VARCHAR(500) DEFAULT NULL COMMENT '城市荣誉',
  updated_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (id)
) ENGINE = InnoDB COMMENT = '家乡基本信息表';

-- -------------------------------------------------------------
-- 5. 家乡新闻表
-- -------------------------------------------------------------
CREATE TABLE news (
  id           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  title        VARCHAR(200) NOT NULL COMMENT '新闻标题',
  category     VARCHAR(50)  NOT NULL DEFAULT '家乡动态' COMMENT '栏目分类',
  cover_url    VARCHAR(1000) DEFAULT NULL COMMENT '封面图片',
  summary      VARCHAR(500) DEFAULT NULL COMMENT '摘要',
  content      LONGTEXT     COMMENT '正文（支持 HTML）',
  author       VARCHAR(50)  DEFAULT NULL COMMENT '作者',
  source       VARCHAR(100) DEFAULT NULL COMMENT '来源',
  views        INT          NOT NULL DEFAULT 0 COMMENT '浏览量',
  is_top       TINYINT      NOT NULL DEFAULT 0 COMMENT '是否置顶：1是 0否',
  status       TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1发布 0草稿',
  publish_time DATETIME     DEFAULT NULL COMMENT '发布时间',
  created_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE = InnoDB COMMENT = '家乡新闻表';

-- -------------------------------------------------------------
-- 6. 家乡美食信息表
-- -------------------------------------------------------------
CREATE TABLE food (
  id              BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  name            VARCHAR(100) NOT NULL COMMENT '美食名称',
  category        VARCHAR(50)  DEFAULT NULL COMMENT '分类：客家菜/小吃/特产等',
  cover_url       VARCHAR(1000) DEFAULT NULL COMMENT '图片',
  intro           VARCHAR(300) DEFAULT NULL COMMENT '一句话简介',
  description     TEXT         COMMENT '详细介绍',
  price_range     VARCHAR(50)  DEFAULT NULL COMMENT '价格区间',
  recommend_place VARCHAR(200) DEFAULT NULL COMMENT '推荐店铺/地点',
  recommend_score DECIMAL(3,1) NOT NULL DEFAULT 5.0 COMMENT '推荐指数（0-5）',
  is_recommend    TINYINT      NOT NULL DEFAULT 0 COMMENT '是否首页推荐：1是 0否',
  sort_order      INT          NOT NULL DEFAULT 0 COMMENT '排序值',
  status          TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1显示 0隐藏',
  created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE = InnoDB COMMENT = '家乡美食信息表';

-- -------------------------------------------------------------
-- 7. 家乡旅游景点信息表
-- -------------------------------------------------------------
CREATE TABLE scenic_spot (
  id              BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  name            VARCHAR(100) NOT NULL COMMENT '景点名称',
  level           VARCHAR(50)  DEFAULT NULL COMMENT '景区等级（如国家4A级）',
  cover_url       VARCHAR(1000) DEFAULT NULL COMMENT '封面图片',
  images          TEXT         COMMENT '图集（逗号分隔的图片地址）',
  address         VARCHAR(200) DEFAULT NULL COMMENT '地址',
  ticket_price    VARCHAR(50)  DEFAULT NULL COMMENT '门票价格',
  open_time       VARCHAR(100) DEFAULT NULL COMMENT '开放时间',
  intro           VARCHAR(300) DEFAULT NULL COMMENT '一句话简介',
  description     TEXT         COMMENT '详细介绍',
  recommend_score DECIMAL(3,1) NOT NULL DEFAULT 5.0 COMMENT '推荐指数（0-5）',
  is_recommend    TINYINT      NOT NULL DEFAULT 0 COMMENT '是否首页推荐：1是 0否',
  sort_order      INT          NOT NULL DEFAULT 0 COMMENT '排序值',
  status          TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1显示 0隐藏',
  created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE = InnoDB COMMENT = '家乡旅游景点信息表';

-- -------------------------------------------------------------
-- 8. 家乡名人信息表
-- -------------------------------------------------------------
CREATE TABLE celebrity (
  id         BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  name       VARCHAR(50)  NOT NULL COMMENT '姓名',
  avatar_url VARCHAR(1000) DEFAULT NULL COMMENT '头像/图片',
  era        VARCHAR(50)  DEFAULT NULL COMMENT '所处时代',
  title      VARCHAR(100) DEFAULT NULL COMMENT '身份称号',
  intro      VARCHAR(300) DEFAULT NULL COMMENT '一句话简介',
  deeds      TEXT         COMMENT '生平事迹',
  sort_order INT          NOT NULL DEFAULT 0 COMMENT '排序值',
  status     TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1显示 0隐藏',
  created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE = InnoDB COMMENT = '家乡名人信息表';

-- -------------------------------------------------------------
-- 9. 家乡人文（民俗/非遗）信息表
-- -------------------------------------------------------------
CREATE TABLE culture (
  id         BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  name       VARCHAR(100) NOT NULL COMMENT '名称',
  category   VARCHAR(50)  DEFAULT NULL COMMENT '分类：非遗/民俗/戏曲等',
  cover_url  VARCHAR(1000) DEFAULT NULL COMMENT '图片',
  intro      VARCHAR(300) DEFAULT NULL COMMENT '一句话简介',
  content    TEXT         COMMENT '详细介绍',
  sort_order INT          NOT NULL DEFAULT 0 COMMENT '排序值',
  status     TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1显示 0隐藏',
  created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE = InnoDB COMMENT = '家乡人文信息表';

-- -------------------------------------------------------------
-- 10. 母校信息表
-- -------------------------------------------------------------
CREATE TABLE university (
  id           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  name         VARCHAR(100) NOT NULL COMMENT '学校名称',
  logo_url     VARCHAR(255) DEFAULT NULL COMMENT '校徽/图片',
  founded_year VARCHAR(20)  DEFAULT NULL COMMENT '创办年份',
  type         VARCHAR(50)  DEFAULT NULL COMMENT '学校类型',
  address      VARCHAR(200) DEFAULT NULL COMMENT '地址',
  website      VARCHAR(200) DEFAULT NULL COMMENT '网址',
  motto        VARCHAR(100) DEFAULT NULL COMMENT '校训',
  intro        VARCHAR(300) DEFAULT NULL COMMENT '一句话简介',
  description  TEXT         COMMENT '详细介绍',
  status       TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1显示 0隐藏',
  created_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE = InnoDB COMMENT = '母校信息表';

-- -------------------------------------------------------------
-- 11. 个人兴趣爱好信息表
-- -------------------------------------------------------------
CREATE TABLE hobby (
  id          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  name        VARCHAR(50)  NOT NULL COMMENT '兴趣名称',
  category    VARCHAR(50)  DEFAULT NULL COMMENT '分类：运动/艺术/生活等',
  icon        VARCHAR(50)  DEFAULT NULL COMMENT '图标（Element Plus 图标名）',
  cover_url   VARCHAR(1000) DEFAULT NULL COMMENT '图片',
  description TEXT         COMMENT '兴趣描述',
  sort_order  INT          NOT NULL DEFAULT 0 COMMENT '排序值',
  status      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1显示 0隐藏',
  created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE = InnoDB COMMENT = '个人兴趣爱好信息表';

-- -------------------------------------------------------------
-- 12. 访客留言表
-- -------------------------------------------------------------
CREATE TABLE message (
  id         BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  nickname   VARCHAR(50)  NOT NULL COMMENT '访客昵称',
  email      VARCHAR(100) DEFAULT NULL COMMENT '访客邮箱',
  content    VARCHAR(1000) NOT NULL COMMENT '留言内容',
  reply      VARCHAR(1000) DEFAULT NULL COMMENT '站长回复',
  status     TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1已通过 0待审核',
  ip         VARCHAR(50)  DEFAULT NULL COMMENT '访客 IP',
  reply_time DATETIME     DEFAULT NULL COMMENT '回复时间',
  created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '留言时间',
  PRIMARY KEY (id)
) ENGINE = InnoDB COMMENT = '访客留言表';

-- -------------------------------------------------------------
-- 13. 友情链接表
-- -------------------------------------------------------------
CREATE TABLE friend_link (
  id         BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  name       VARCHAR(100) NOT NULL COMMENT '站点名称',
  url        VARCHAR(255) NOT NULL COMMENT '站点地址',
  logo_url   VARCHAR(255) DEFAULT NULL COMMENT '图标',
  sort_order INT          NOT NULL DEFAULT 0 COMMENT '排序值',
  status     TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1显示 0隐藏',
  created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE = InnoDB COMMENT = '友情链接表';

-- -------------------------------------------------------------
-- 14. 站点配置表
-- -------------------------------------------------------------
CREATE TABLE site_config (
  id           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  config_key   VARCHAR(50)  NOT NULL COMMENT '配置键',
  config_value VARCHAR(500) DEFAULT NULL COMMENT '配置值',
  remark       VARCHAR(200) DEFAULT NULL COMMENT '配置说明',
  PRIMARY KEY (id),
  UNIQUE KEY uk_config_key (config_key)
) ENGINE = InnoDB COMMENT = '站点配置表';
