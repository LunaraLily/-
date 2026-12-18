/**
 * 生成网站配套的 SVG 配图（渐变山水风格，离线可用）。
 * 运行：node scripts/generate-images.mjs
 */
import fs from 'node:fs'
import path from 'node:path'

const outDir = path.resolve(process.cwd(), 'public/images')
fs.mkdirSync(outDir, { recursive: true })

const palettes = {
  jade: ['#0f3d33', '#2a7a62', '#0a2620', '#e9d9a8'],
  ink: ['#1b2a33', '#4a6570', '#0d1a20', '#efe8d6'],
  gold: ['#43341d', '#96723a', '#2a2113', '#f4e7c6'],
  plum: ['#3a1d29', '#8a4553', '#26121a', '#f0ded1'],
  mist: ['#3f545b', '#95aba9', '#25373c', '#f8f3e6'],
  clay: ['#58301f', '#b06a44', '#331b12', '#f7e6c6'],
  tea: ['#2c3a22', '#78884b', '#1d2516', '#f2e9c9']
}

function frame(w, h, title, subtitle, palette, variant, label) {
  const [from, to, ink, sun] = palettes[palette]
  const gid = `g${Math.random().toString(36).slice(2, 8)}`
  const mid = `${palette}${variant}`
  const mountain = variant === 1
    ? `<path d="M0 ${h * 0.74} C ${w * 0.18} ${h * 0.52}, ${w * 0.3} ${h * 0.82}, ${w * 0.48} ${h * 0.63} S ${w * 0.78} ${h * 0.55}, ${w} ${h * 0.72} L ${w} ${h} L 0 ${h} Z" fill="${ink}" opacity="0.55"/>
       <path d="M0 ${h * 0.84} C ${w * 0.22} ${h * 0.7}, ${w * 0.4} ${h * 0.9}, ${w * 0.6} ${h * 0.78} S ${w * 0.82} ${h * 0.72}, ${w} ${h * 0.84} L ${w} ${h} L 0 ${h} Z" fill="${ink}" opacity="0.85"/>`
    : variant === 2
      ? `<path d="M0 ${h * 0.7} Q ${w * 0.25} ${h * 0.5} ${w * 0.5} ${h * 0.68} T ${w} ${h * 0.66} L ${w} ${h} L 0 ${h} Z" fill="${ink}" opacity="0.45"/>
         <path d="M0 ${h * 0.82} Q ${w * 0.3} ${h * 0.64} ${w * 0.58} ${h * 0.8} T ${w} ${h * 0.78} L ${w} ${h} L 0 ${h} Z" fill="${ink}" opacity="0.8"/>`
      : `<path d="M0 ${h * 0.78} L ${w * 0.2} ${h * 0.5} L ${w * 0.36} ${h * 0.72} L ${w * 0.55} ${h * 0.44} L ${w * 0.72} ${h * 0.7} L ${w * 0.88} ${h * 0.52} L ${w} ${h * 0.74} L ${w} ${h} L 0 ${h} Z" fill="${ink}" opacity="0.62"/>
         <path d="M0 ${h * 0.88} L ${w * 0.28} ${h * 0.7} L ${w * 0.52} ${h * 0.86} L ${w * 0.78} ${h * 0.68} L ${w} ${h * 0.84} L ${w} ${h} L 0 ${h} Z" fill="${ink}" opacity="0.9"/>`

  const mist = variant === 2
    ? `<ellipse cx="${w * 0.5}" cy="${h * 0.72}" rx="${w * 0.55}" ry="${h * 0.06}" fill="#ffffff" opacity="0.14"/>
       <ellipse cx="${w * 0.32}" cy="${h * 0.8}" rx="${w * 0.4}" ry="${h * 0.05}" fill="#ffffff" opacity="0.1"/>`
    : ''

  return `<svg xmlns="http://www.w3.org/2000/svg" width="${w}" height="${h}" viewBox="0 0 ${w} ${h}">
  <defs>
    <linearGradient id="${gid}" x1="0" y1="0" x2="1" y2="1">
      <stop offset="0%" stop-color="${from}"/>
      <stop offset="100%" stop-color="${to}"/>
    </linearGradient>
    <radialGradient id="${gid}s" cx="50%" cy="50%" r="50%">
      <stop offset="0%" stop-color="${sun}" stop-opacity="0.95"/>
      <stop offset="100%" stop-color="${sun}" stop-opacity="0"/>
    </radialGradient>
  </defs>
  <rect width="${w}" height="${h}" fill="url(#${gid})"/>
  <circle cx="${w * 0.74}" cy="${h * 0.3}" r="${Math.min(w, h) * 0.22}" fill="url(#${gid}s)"/>
  <circle cx="${w * 0.74}" cy="${h * 0.3}" r="${Math.min(w, h) * 0.075}" fill="${sun}" opacity="0.9"/>
  ${mountain}
  ${mist}
  <rect x="${w * 0.055}" y="${h * 0.07}" width="${w * 0.89}" height="${h * 0.86}" fill="none" stroke="${sun}" stroke-opacity="0.32" stroke-width="1.5"/>
  <text x="${w * 0.09}" y="${h * 0.9}" fill="${sun}" fill-opacity="0.6" font-size="${Math.min(w, h) * 0.026}" font-family="'Georgia',serif" letter-spacing="2">${label}</text>
  <rect x="${w - w * 0.11}" y="${h - h * 0.145}" width="${Math.min(w, h) * 0.062}" height="${Math.min(w, h) * 0.062}" fill="none" stroke="${sun}" stroke-opacity="0.55"/>
  <text x="${w - w * 0.11 + Math.min(w, h) * 0.031}" y="${h - h * 0.145 + Math.min(w, h) * 0.043}" text-anchor="middle" fill="${sun}" fill-opacity="0.85" font-size="${Math.min(w, h) * 0.034}" font-family="'Songti SC','STSong',serif">余</text>
</svg>`
}

function avatar(name, palette, variant) {
  const [from, to, ink, sun] = palettes[palette]
  const gid = `a${Math.random().toString(36).slice(2, 8)}`
  return `<svg xmlns="http://www.w3.org/2000/svg" width="640" height="640" viewBox="0 0 640 640">
  <defs>
    <linearGradient id="${gid}" x1="0" y1="0" x2="1" y2="1">
      <stop offset="0%" stop-color="${from}"/><stop offset="100%" stop-color="${to}"/>
    </linearGradient>
  </defs>
  <rect width="640" height="640" fill="url(#${gid})"/>
  <circle cx="520" cy="140" r="120" fill="${sun}" opacity="0.1"/>
  ${variant === 0 ? `<path d="M0 500 Q 160 440 320 496 T 640 486 L 640 640 L 0 640 Z" fill="${ink}" opacity="0.5"/>` : `<path d="M0 470 L 200 300 L 340 452 L 500 332 L 640 468 L 640 640 L 0 640 Z" fill="${ink}" opacity="0.45"/>`}
  <rect x="40" y="40" width="560" height="560" fill="none" stroke="${sun}" stroke-opacity="0.3"/>
  <text x="320" y="372" text-anchor="middle" fill="${sun}" font-size="220" font-family="'Source Han Serif SC','Songti SC','STSong',serif">${name}</text>
</svg>`
}

const covers = [
  ['banner-1', '梅关古道', '一步跨两省 · 一关通南北', 'jade', 1, 'DAYU · MEIGUAN ANCIENT ROAD'],
  ['banner-2', '云上丫山', '国家 4A 级旅游景区 · 森林康养胜地', 'mist', 2, 'DAYU · YASHAN SCENIC AREA'],
  ['banner-3', '牡丹亭', '情不知所起 · 一往而深', 'plum', 3, 'DAYU · PEONY PAVILION'],
  ['profile-cover', '大余', '世界钨都 · 牡丹亭故乡', 'jade', 3, 'JIANGXI · GANZHOU · DAYU'],
  ['news-1', '庾岭寒梅', '梅关古道赏梅季', 'plum', 1, 'DAYU NEWS'],
  ['news-2', '森林康养', '丫山入选省级基地', 'tea', 2, 'DAYU NEWS'],
  ['news-3', '南安板鸭', '四百年非遗技艺', 'clay', 3, 'DAYU NEWS'],
  ['news-4', '世界钨都', '钨产业转型升级', 'ink', 1, 'DAYU NEWS'],
  ['news-5', '牡丹亭文化节', '游园惊梦 · 穿越古今', 'plum', 2, 'DAYU NEWS'],
  ['news-6', '教育民生', '优质学位扩容', 'jade', 2, 'DAYU NEWS'],
  ['news-7', '章江源头', '守护一江清水', 'mist', 2, 'DAYU NEWS'],
  ['news-8', '金边瑞香', '花开致富路', 'gold', 3, 'DAYU NEWS'],
  ['food-1', '南安板鸭', '四百余年腊香', 'clay', 3, 'DAYU FOOD'],
  ['food-2', '艾米果', '清明时节的清香', 'tea', 2, 'DAYU FOOD'],
  ['food-3', '黄元米果', '金黄筋道的年味', 'gold', 3, 'DAYU FOOD'],
  ['food-4', '荷包胙', '荷叶裹香 · 客家宴席', 'clay', 1, 'DAYU FOOD'],
  ['food-5', '酸酒鸭', '米酒酸香 · 开胃下饭', 'gold', 2, 'DAYU FOOD'],
  ['food-6', '客家酿豆腐', '无酿不成席', 'tea', 3, 'DAYU FOOD'],
  ['food-7', '状元糕', '金榜题名的祝福', 'gold', 1, 'DAYU FOOD'],
  ['food-8', '大余烫皮', '薄如纸的米香', 'clay', 2, 'DAYU FOOD'],
  ['scenic-1', '梅关古道', '岭南第一关', 'jade', 1, 'DAYU SCENIC'],
  ['scenic-2', '丫山风景区', '云海 · 瀑布 · 森林', 'mist', 2, 'DAYU SCENIC'],
  ['scenic-3', '牡丹亭公园', '游园惊梦', 'plum', 3, 'DAYU SCENIC'],
  ['scenic-4', '南安府衙', '明清府治遗存', 'ink', 1, 'DAYU SCENIC'],
  ['scenic-5', '嘉祐寺塔', '千年古塔', 'ink', 3, 'DAYU SCENIC'],
  ['scenic-6', '西华山钨矿', '中国钨工业发源地', 'ink', 1, 'DAYU SCENIC'],
  ['scenic-7', '章江源湿地', '山水相依 · 白鹭翩飞', 'mist', 2, 'DAYU SCENIC'],
  ['scenic-8', '丫山茶园', '云雾高山出好茶', 'tea', 3, 'DAYU SCENIC'],
  ['culture-1', '梅关古道文化', '千年南北大通道', 'jade', 1, 'DAYU CULTURE'],
  ['culture-2', '牡丹亭文化', '东方爱情的千古绝唱', 'plum', 2, 'DAYU CULTURE'],
  ['culture-3', '客家文化', '纯客家县的烟火人间', 'clay', 3, 'DAYU CULTURE'],
  ['culture-4', '钨都文化', '百年矿山的城市记忆', 'ink', 1, 'DAYU CULTURE'],
  ['culture-5', '瑞香花卉文化', '中国金边瑞香之乡', 'gold', 2, 'DAYU CULTURE'],
  ['hobby-1', '篮球', '热爱 · 团队 · 拼搏', 'ink', 1, 'MY HOBBY'],
  ['hobby-2', '摄影', '记录家乡的光影', 'mist', 2, 'MY HOBBY'],
  ['hobby-3', '徒步', '用脚步丈量山水', 'tea', 3, 'MY HOBBY'],
  ['hobby-4', '编程', '用代码搭建世界', 'jade', 1, 'MY HOBBY'],
  ['hobby-5', '阅读', '在书里遇见远方', 'plum', 2, 'MY HOBBY'],
  ['hobby-6', '美食', '人间烟火最抚人心', 'clay', 3, 'MY HOBBY'],
  ['univ-1', '大余中学', '1939 · 省级重点中学', 'jade', 1, 'MY SCHOOL'],
  ['univ-2', '南安中学', '崇德尚学 · 和谐进取', 'tea', 2, 'MY SCHOOL'],
  ['univ-3', '东门小学', '百年老校 · 启蒙时光', 'gold', 3, 'MY SCHOOL']
]

for (const [name, title, subtitle, palette, variant, label] of covers) {
  fs.writeFileSync(path.join(outDir, `${name}.svg`), frame(1200, 750, title, subtitle, palette, variant, label))
}

const people = [
  ['celebrity-1', '张', 'gold', 0],
  ['celebrity-2', '苏', 'ink', 1],
  ['celebrity-3', '文', 'jade', 0],
  ['celebrity-4', '汤', 'plum', 1],
  ['celebrity-5', '王', 'tea', 0],
  ['celebrity-6', '陈', 'clay', 1],
  ['celebrity-7', '毛', 'ink', 0]
]
for (const [name, char, palette, variant] of people) {
  fs.writeFileSync(path.join(outDir, `${name}.svg`), avatar(char, palette, variant))
}

fs.writeFileSync(path.join(outDir, 'avatar-owner.svg'), avatar('刘', 'jade', 0))

console.log(`generated ${covers.length + people.length + 1} svg images -> ${outDir}`)
