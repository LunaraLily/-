/**
 * 后台内容管理配置：新增一张数据表时，只需在这里补充一份配置。
 */
export const resources = {
  banners: {
    title: '首页轮播图',
    desc: '管理首页顶部的大图轮播与文案',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'imageUrl', label: '图片', type: 'image', width: 150 },
      { prop: 'title', label: '标题', minWidth: 160 },
      { prop: 'subtitle', label: '副标题', minWidth: 180 },
      { prop: 'sortOrder', label: '排序', width: 80 },
      { prop: 'status', label: '状态', type: 'status', width: 90 }
    ],
    fields: [
      { prop: 'title', label: '标题', type: 'input', required: true },
      { prop: 'subtitle', label: '副标题', type: 'input' },
      { prop: 'imageUrl', label: '轮播图片', type: 'image', required: true },
      { prop: 'linkUrl', label: '跳转地址', type: 'input', placeholder: '例如 /scenic' },
      { prop: 'sortOrder', label: '排序值', type: 'number', default: 0 },
      { prop: 'status', label: '显示状态', type: 'switch', default: 1 }
    ]
  },

  news: {
    title: '家乡新闻',
    desc: '发布、编辑家乡资讯与动态',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'coverUrl', label: '封面', type: 'image', width: 120 },
      { prop: 'title', label: '标题', minWidth: 220 },
      { prop: 'category', label: '栏目', width: 110 },
      { prop: 'views', label: '阅读', width: 80 },
      { prop: 'isTop', label: '置顶', type: 'status', width: 80, statusMap: { 1: '置顶', 0: '普通' } },
      { prop: 'publishTime', label: '发布时间', width: 170 },
      { prop: 'status', label: '状态', type: 'status', width: 90, statusMap: { 1: '已发布', 0: '草稿' } }
    ],
    fields: [
      { prop: 'title', label: '新闻标题', type: 'input', required: true },
      { prop: 'category', label: '栏目分类', type: 'select', options: ['文旅动态', '生态大余', '人文大余', '经济发展', '教育民生', '乡村振兴'], required: true },
      { prop: 'coverUrl', label: '封面图片', type: 'image' },
      { prop: 'summary', label: '摘要', type: 'textarea', rows: 2 },
      { prop: 'content', label: '正文内容（支持 HTML）', type: 'textarea', rows: 10 },
      { prop: 'author', label: '作者', type: 'input' },
      { prop: 'source', label: '来源', type: 'input' },
      { prop: 'views', label: '浏览量', type: 'number', default: 0 },
      { prop: 'isTop', label: '是否置顶', type: 'switch', default: 0 },
      { prop: 'status', label: '发布状态', type: 'switch', default: 1 },
      { prop: 'publishTime', label: '发布时间', type: 'datetime' }
    ]
  },

  foods: {
    title: '家乡美食',
    desc: '维护家乡特色美食信息',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'coverUrl', label: '图片', type: 'image', width: 120 },
      { prop: 'name', label: '名称', width: 150 },
      { prop: 'category', label: '分类', width: 120 },
      { prop: 'priceRange', label: '价格', width: 120 },
      { prop: 'recommendScore', label: '推荐指数', width: 100 },
      { prop: 'isRecommend', label: '首页推荐', type: 'status', width: 100, statusMap: { 1: '推荐', 0: '普通' } },
      { prop: 'sortOrder', label: '排序', width: 80 },
      { prop: 'status', label: '状态', type: 'status', width: 90 }
    ],
    fields: [
      { prop: 'name', label: '美食名称', type: 'input', required: true },
      { prop: 'category', label: '分类', type: 'select', options: ['客家特产', '客家小吃', '客家菜', '客家名菜', '传统糕点'], required: true },
      { prop: 'coverUrl', label: '图片', type: 'image' },
      { prop: 'intro', label: '一句话简介', type: 'textarea', rows: 2 },
      { prop: 'description', label: '详细介绍（支持 HTML）', type: 'textarea', rows: 6 },
      { prop: 'priceRange', label: '价格区间', type: 'input' },
      { prop: 'recommendPlace', label: '推荐去处', type: 'input' },
      { prop: 'recommendScore', label: '推荐指数（0-5）', type: 'number', step: 0.1 },
      { prop: 'isRecommend', label: '首页推荐', type: 'switch', default: 0 },
      { prop: 'sortOrder', label: '排序值', type: 'number', default: 0 },
      { prop: 'status', label: '显示状态', type: 'switch', default: 1 }
    ]
  },

  scenics: {
    title: '旅游景点',
    desc: '维护家乡景点、门票与开放信息',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'coverUrl', label: '图片', type: 'image', width: 120 },
      { prop: 'name', label: '景点名称', width: 160 },
      { prop: 'level', label: '景区等级', width: 160 },
      { prop: 'ticketPrice', label: '门票', width: 140 },
      { prop: 'isRecommend', label: '首页推荐', type: 'status', width: 100, statusMap: { 1: '推荐', 0: '普通' } },
      { prop: 'sortOrder', label: '排序', width: 80 },
      { prop: 'status', label: '状态', type: 'status', width: 90 }
    ],
    fields: [
      { prop: 'name', label: '景点名称', type: 'input', required: true },
      { prop: 'level', label: '景区等级', type: 'input' },
      { prop: 'coverUrl', label: '封面图片', type: 'image' },
      { prop: 'images', label: '图集地址（逗号分隔）', type: 'textarea', rows: 2 },
      { prop: 'address', label: '地址', type: 'input' },
      { prop: 'ticketPrice', label: '门票价格', type: 'input' },
      { prop: 'openTime', label: '开放时间', type: 'input' },
      { prop: 'intro', label: '一句话简介', type: 'textarea', rows: 2 },
      { prop: 'description', label: '详细介绍（支持 HTML）', type: 'textarea', rows: 6 },
      { prop: 'recommendScore', label: '推荐指数（0-5）', type: 'number', step: 0.1 },
      { prop: 'isRecommend', label: '首页推荐', type: 'switch', default: 0 },
      { prop: 'sortOrder', label: '排序值', type: 'number', default: 0 },
      { prop: 'status', label: '显示状态', type: 'switch', default: 1 }
    ]
  },

  celebrities: {
    title: '家乡名人',
    desc: '维护大余历史名人及其事迹',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'avatarUrl', label: '头像', type: 'image', width: 90 },
      { prop: 'name', label: '姓名', width: 120 },
      { prop: 'era', label: '时代', width: 100 },
      { prop: 'title', label: '身份', minWidth: 160 },
      { prop: 'sortOrder', label: '排序', width: 80 },
      { prop: 'status', label: '状态', type: 'status', width: 90 }
    ],
    fields: [
      { prop: 'name', label: '姓名', type: 'input', required: true },
      { prop: 'avatarUrl', label: '头像', type: 'image' },
      { prop: 'era', label: '所处时代', type: 'input' },
      { prop: 'title', label: '身份称号', type: 'input' },
      { prop: 'intro', label: '一句话简介', type: 'textarea', rows: 2 },
      { prop: 'deeds', label: '生平事迹（支持 HTML）', type: 'textarea', rows: 8 },
      { prop: 'sortOrder', label: '排序值', type: 'number', default: 0 },
      { prop: 'status', label: '显示状态', type: 'switch', default: 1 }
    ]
  },

  cultures: {
    title: '家乡人文',
    desc: '维护古道、戏曲、客家等人文内容',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'coverUrl', label: '图片', type: 'image', width: 120 },
      { prop: 'name', label: '名称', width: 180 },
      { prop: 'category', label: '分类', width: 120 },
      { prop: 'sortOrder', label: '排序', width: 80 },
      { prop: 'status', label: '状态', type: 'status', width: 90 }
    ],
    fields: [
      { prop: 'name', label: '名称', type: 'input', required: true },
      { prop: 'category', label: '分类', type: 'input' },
      { prop: 'coverUrl', label: '图片', type: 'image' },
      { prop: 'intro', label: '一句话简介', type: 'textarea', rows: 2 },
      { prop: 'content', label: '详细介绍（支持 HTML）', type: 'textarea', rows: 8 },
      { prop: 'sortOrder', label: '排序值', type: 'number', default: 0 },
      { prop: 'status', label: '显示状态', type: 'switch', default: 1 }
    ]
  },

  universities: {
    title: '母校信息',
    desc: '维护我的母校介绍',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'logoUrl', label: '图片', type: 'image', width: 120 },
      { prop: 'name', label: '学校名称', minWidth: 180 },
      { prop: 'type', label: '类型', width: 160 },
      { prop: 'foundedYear', label: '创办时间', width: 110 },
      { prop: 'status', label: '状态', type: 'status', width: 90 }
    ],
    fields: [
      { prop: 'name', label: '学校名称', type: 'input', required: true },
      { prop: 'logoUrl', label: '图片', type: 'image' },
      { prop: 'foundedYear', label: '创办年份', type: 'input' },
      { prop: 'type', label: '学校类型', type: 'input' },
      { prop: 'address', label: '地址', type: 'input' },
      { prop: 'website', label: '学校网址', type: 'input' },
      { prop: 'motto', label: '校训', type: 'input' },
      { prop: 'intro', label: '一句话简介', type: 'textarea', rows: 2 },
      { prop: 'description', label: '详细介绍（支持 HTML）', type: 'textarea', rows: 6 },
      { prop: 'status', label: '显示状态', type: 'switch', default: 1 }
    ]
  },

  hobbies: {
    title: '兴趣爱好',
    desc: '维护个人兴趣爱好',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'coverUrl', label: '图片', type: 'image', width: 120 },
      { prop: 'name', label: '名称', width: 150 },
      { prop: 'category', label: '分类', width: 100 },
      { prop: 'icon', label: '图标', width: 120 },
      { prop: 'sortOrder', label: '排序', width: 80 },
      { prop: 'status', label: '状态', type: 'status', width: 90 }
    ],
    fields: [
      { prop: 'name', label: '兴趣名称', type: 'input', required: true },
      { prop: 'category', label: '分类', type: 'select', options: ['运动', '艺术', '生活', '学习', '其他'], required: true },
      { prop: 'icon', label: '图标名（Element Plus）', type: 'input', placeholder: '例如 Basketball、Camera' },
      { prop: 'coverUrl', label: '图片', type: 'image' },
      { prop: 'description', label: '描述', type: 'textarea', rows: 4 },
      { prop: 'sortOrder', label: '排序值', type: 'number', default: 0 },
      { prop: 'status', label: '显示状态', type: 'switch', default: 1 }
    ]
  },

  messages: {
    title: '访客留言',
    desc: '查看访客留言并进行回复',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'nickname', label: '昵称', width: 130 },
      { prop: 'content', label: '留言内容', minWidth: 260 },
      { prop: 'reply', label: '站长回复', minWidth: 200 },
      { prop: 'createdAt', label: '留言时间', width: 170 },
      { prop: 'status', label: '状态', type: 'status', width: 90 }
    ],
    fields: [
      { prop: 'nickname', label: '昵称', type: 'input', required: true },
      { prop: 'email', label: '邮箱', type: 'input' },
      { prop: 'content', label: '留言内容', type: 'textarea', rows: 4, required: true },
      { prop: 'reply', label: '站长回复', type: 'textarea', rows: 4 },
      { prop: 'status', label: '显示状态', type: 'switch', default: 1 }
    ]
  },

  links: {
    title: '友情链接',
    desc: '维护页脚友情链接',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'name', label: '站点名称', minWidth: 180 },
      { prop: 'url', label: '站点地址', minWidth: 240 },
      { prop: 'sortOrder', label: '排序', width: 80 },
      { prop: 'status', label: '状态', type: 'status', width: 90 }
    ],
    fields: [
      { prop: 'name', label: '站点名称', type: 'input', required: true },
      { prop: 'url', label: '站点地址', type: 'input', required: true },
      { prop: 'logoUrl', label: '图标', type: 'image' },
      { prop: 'sortOrder', label: '排序值', type: 'number', default: 0 },
      { prop: 'status', label: '显示状态', type: 'switch', default: 1 }
    ]
  },

  configs: {
    title: '站点配置',
    desc: '维护站点名称、站长信息等全局配置',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'configKey', label: '配置键', width: 180 },
      { prop: 'configValue', label: '配置值', minWidth: 300 },
      { prop: 'remark', label: '说明', minWidth: 180 }
    ],
    fields: [
      { prop: 'configKey', label: '配置键', type: 'input', required: true },
      { prop: 'configValue', label: '配置值', type: 'textarea', rows: 3 },
      { prop: 'remark', label: '说明', type: 'input' }
    ]
  },

  profile: {
    title: '家乡基本信息',
    desc: '维护家乡概况页面的文字内容',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'name', label: '家乡名称', width: 140 },
      { prop: 'slogan', label: '宣传语', minWidth: 240 },
      { prop: 'area', label: '面积', width: 140 },
      { prop: 'population', label: '人口', width: 120 },
      { prop: 'updatedAt', label: '更新时间', width: 170 }
    ],
    fields: [
      { prop: 'name', label: '家乡名称', type: 'input', required: true },
      { prop: 'englishName', label: '英文名称', type: 'input' },
      { prop: 'slogan', label: '宣传语', type: 'input' },
      { prop: 'coverUrl', label: '封面图片', type: 'image' },
      { prop: 'area', label: '面积', type: 'input' },
      { prop: 'population', label: '人口', type: 'input' },
      { prop: 'location', label: '地理位置', type: 'textarea', rows: 2 },
      { prop: 'history', label: '历史沿革（支持 HTML）', type: 'textarea', rows: 6 },
      { prop: 'geography', label: '地理环境（支持 HTML）', type: 'textarea', rows: 6 },
      { prop: 'economy', label: '经济发展（支持 HTML）', type: 'textarea', rows: 6 },
      { prop: 'education', label: '教育事业（支持 HTML）', type: 'textarea', rows: 6 },
      { prop: 'cultureIntro', label: '人文特色（支持 HTML）', type: 'textarea', rows: 6 },
      { prop: 'honor', label: '城市荣誉', type: 'input' }
    ]
  },

  users: {
    title: '前台用户',
    desc: '查看和管理前台注册用户',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'username', label: '账号', width: 140 },
      { prop: 'nickname', label: '昵称', width: 140 },
      { prop: 'email', label: '邮箱', minWidth: 190 },
      { prop: 'phone', label: '手机号', width: 140 },
      { prop: 'createdAt', label: '注册时间', width: 170 },
      { prop: 'status', label: '状态', type: 'status', width: 90 }
    ],
    fields: [
      { prop: 'username', label: '账号', type: 'input', required: true },
      { prop: 'password', label: '密码（编辑时留空表示不修改）', type: 'password' },
      { prop: 'nickname', label: '昵称', type: 'input' },
      { prop: 'email', label: '邮箱', type: 'input' },
      { prop: 'phone', label: '手机号', type: 'input' },
      { prop: 'avatar', label: '头像', type: 'image' },
      { prop: 'status', label: '账号状态', type: 'switch', default: 1 }
    ]
  },

  admins: {
    title: '管理员账号',
    desc: '管理系统管理员',
    columns: [
      { prop: 'id', label: 'ID', width: 70 },
      { prop: 'username', label: '账号', width: 150 },
      { prop: 'nickname', label: '昵称', width: 150 },
      { prop: 'role', label: '角色', width: 110 },
      { prop: 'lastLoginTime', label: '最后登录', width: 180 },
      { prop: 'status', label: '状态', type: 'status', width: 90 }
    ],
    fields: [
      { prop: 'username', label: '账号', type: 'input', required: true },
      { prop: 'password', label: '密码（编辑时留空表示不修改）', type: 'password' },
      { prop: 'nickname', label: '昵称', type: 'input' },
      { prop: 'avatar', label: '头像', type: 'image' },
      { prop: 'role', label: '角色', type: 'select', options: ['ADMIN', 'EDITOR'], default: 'ADMIN' },
      { prop: 'status', label: '账号状态', type: 'switch', default: 1 }
    ]
  }
}

export const menuGroups = [
  {
    title: '内容管理',
    items: ['banners', 'news', 'foods', 'scenics', 'celebrities', 'cultures', 'universities', 'hobbies']
  },
  {
    title: '站点与互动',
    items: ['messages', 'profile', 'configs', 'links']
  },
  {
    title: '系统管理',
    items: ['users', 'admins']
  }
]
