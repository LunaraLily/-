package com.dayu.site.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dayu.site.common.BusinessException;
import com.dayu.site.common.Result;
import com.dayu.site.entity.Banner;
import com.dayu.site.entity.Celebrity;
import com.dayu.site.entity.Culture;
import com.dayu.site.entity.Food;
import com.dayu.site.entity.FriendLink;
import com.dayu.site.entity.Hobby;
import com.dayu.site.entity.HometownProfile;
import com.dayu.site.entity.News;
import com.dayu.site.entity.ScenicSpot;
import com.dayu.site.entity.SiteConfig;
import com.dayu.site.entity.University;
import com.dayu.site.service.BannerService;
import com.dayu.site.service.CelebrityService;
import com.dayu.site.service.CultureService;
import com.dayu.site.service.FoodService;
import com.dayu.site.service.FriendLinkService;
import com.dayu.site.service.HobbyService;
import com.dayu.site.service.HometownProfileService;
import com.dayu.site.service.NewsService;
import com.dayu.site.service.ScenicSpotService;
import com.dayu.site.service.SiteConfigService;
import com.dayu.site.service.UniversityService;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 前台数据接口：所有栏目均通过 axios 调用本控制器获取数据
 */
@RestController
@RequestMapping("/api/public")
public class PublicController {

    private final BannerService bannerService;
    private final HometownProfileService profileService;
    private final NewsService newsService;
    private final FoodService foodService;
    private final ScenicSpotService scenicService;
    private final CelebrityService celebrityService;
    private final CultureService cultureService;
    private final UniversityService universityService;
    private final HobbyService hobbyService;
    private final FriendLinkService friendLinkService;
    private final SiteConfigService siteConfigService;

    public PublicController(BannerService bannerService, HometownProfileService profileService,
                            NewsService newsService, FoodService foodService, ScenicSpotService scenicService,
                            CelebrityService celebrityService, CultureService cultureService,
                            UniversityService universityService, HobbyService hobbyService,
                            FriendLinkService friendLinkService, SiteConfigService siteConfigService) {
        this.bannerService = bannerService;
        this.profileService = profileService;
        this.newsService = newsService;
        this.foodService = foodService;
        this.scenicService = scenicService;
        this.celebrityService = celebrityService;
        this.cultureService = cultureService;
        this.universityService = universityService;
        this.hobbyService = hobbyService;
        this.friendLinkService = friendLinkService;
        this.siteConfigService = siteConfigService;
    }

    /**
     * 首页聚合数据：一次请求返回首页所有栏目内容
     */
    @GetMapping("/home")
    public Result<Map<String, Object>> home() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("banners", bannerService.list(new LambdaQueryWrapper<Banner>()
                .eq(Banner::getStatus, 1).orderByAsc(Banner::getSortOrder)));
        data.put("profile", profileService.list(new LambdaQueryWrapper<HometownProfile>()
                .orderByAsc(HometownProfile::getId)).stream().findFirst().orElse(null));
        data.put("news", newsService.list(new LambdaQueryWrapper<News>()
                .select(News::getId, News::getTitle, News::getCategory, News::getCoverUrl,
                        News::getSummary, News::getViews, News::getIsTop, News::getPublishTime)
                .eq(News::getStatus, 1)
                .orderByDesc(News::getIsTop)
                .orderByDesc(News::getPublishTime)
                .last("LIMIT 6")));
        data.put("foods", foodService.list(new LambdaQueryWrapper<Food>()
                .eq(Food::getStatus, 1).eq(Food::getIsRecommend, 1)
                .orderByAsc(Food::getSortOrder).last("LIMIT 4")));
        data.put("scenics", scenicService.list(new LambdaQueryWrapper<ScenicSpot>()
                .eq(ScenicSpot::getStatus, 1).eq(ScenicSpot::getIsRecommend, 1)
                .orderByAsc(ScenicSpot::getSortOrder).last("LIMIT 4")));
        data.put("celebrities", celebrityService.list(new LambdaQueryWrapper<Celebrity>()
                .eq(Celebrity::getStatus, 1)
                .orderByAsc(Celebrity::getSortOrder).last("LIMIT 4")));
        data.put("cultures", cultureService.list(new LambdaQueryWrapper<Culture>()
                .eq(Culture::getStatus, 1)
                .orderByAsc(Culture::getSortOrder).last("LIMIT 3")));
        data.put("hobbies", hobbyService.list(new LambdaQueryWrapper<Hobby>()
                .eq(Hobby::getStatus, 1).orderByAsc(Hobby::getSortOrder)));
        data.put("universities", universityService.list(new LambdaQueryWrapper<University>()
                .eq(University::getStatus, 1).orderByAsc(University::getId)));
        data.put("links", friendLinkService.list(new LambdaQueryWrapper<FriendLink>()
                .eq(FriendLink::getStatus, 1).orderByAsc(FriendLink::getSortOrder)));
        data.put("config", configMap());
        return Result.success(data);
    }

    /** 轮播图 */
    @GetMapping("/banners")
    public Result<List<Banner>> banners() {
        return Result.success(bannerService.list(new LambdaQueryWrapper<Banner>()
                .eq(Banner::getStatus, 1).orderByAsc(Banner::getSortOrder)));
    }

    /** 家乡基本信息 */
    @GetMapping("/profile")
    public Result<HometownProfile> profile() {
        return Result.success(profileService.list(new LambdaQueryWrapper<HometownProfile>()
                .orderByAsc(HometownProfile::getId)).stream().findFirst().orElse(null));
    }

    /** 新闻分页列表 */
    @GetMapping("/news")
    public Result<Page<News>> newsPage(@RequestParam(defaultValue = "1") long page,
                                       @RequestParam(defaultValue = "6") long size,
                                       @RequestParam(required = false) String category,
                                       @RequestParam(required = false) String keyword) {
        Page<News> pageParam = new Page<>(Math.max(page, 1), Math.min(Math.max(size, 1), 50));
        LambdaQueryWrapper<News> wrapper = new LambdaQueryWrapper<News>()
                .select(News::getId, News::getTitle, News::getCategory, News::getCoverUrl,
                        News::getSummary, News::getAuthor, News::getSource, News::getViews,
                        News::getIsTop, News::getPublishTime)
                .eq(News::getStatus, 1)
                .eq(StringUtils.hasText(category), News::getCategory, category)
                .and(StringUtils.hasText(keyword), w -> w.like(News::getTitle, keyword)
                        .or().like(News::getSummary, keyword))
                .orderByDesc(News::getIsTop)
                .orderByDesc(News::getPublishTime);
        return Result.success(newsService.page(pageParam, wrapper));
    }

    /** 新闻详情（自动累加浏览量） */
    @GetMapping("/news/{id}")
    public Result<News> newsDetail(@PathVariable Long id) {
        News news = newsService.getById(id);
        if (news == null || news.getStatus() == null || news.getStatus() != 1) {
            throw new BusinessException(404, "新闻不存在或已下架");
        }
        newsService.update(new com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper<News>()
                .eq("id", id).setSql("views = views + 1"));
        news.setViews(news.getViews() == null ? 1 : news.getViews() + 1);
        return Result.success(news);
    }

    /** 新闻栏目分类 */
    @GetMapping("/news/categories")
    public Result<List<String>> newsCategories() {
        List<String> categories = newsService.list(new QueryWrapper<News>()
                        .select("DISTINCT category").eq("status", 1))
                .stream().map(News::getCategory).filter(StringUtils::hasText).toList();
        return Result.success(categories);
    }

    /** 美食列表 */
    @GetMapping("/foods")
    public Result<List<Food>> foods(@RequestParam(required = false) String category) {
        return Result.success(foodService.list(new LambdaQueryWrapper<Food>()
                .eq(Food::getStatus, 1)
                .eq(StringUtils.hasText(category), Food::getCategory, category)
                .orderByAsc(Food::getSortOrder).orderByDesc(Food::getId)));
    }

    /** 美食分类 */
    @GetMapping("/foods/categories")
    public Result<List<String>> foodCategories() {
        return Result.success(foodService.list(new QueryWrapper<Food>().select("DISTINCT category").eq("status", 1))
                .stream().map(Food::getCategory).filter(StringUtils::hasText).toList());
    }

    /** 景点列表 */
    @GetMapping("/scenics")
    public Result<List<ScenicSpot>> scenics() {
        return Result.success(scenicService.list(new LambdaQueryWrapper<ScenicSpot>()
                .eq(ScenicSpot::getStatus, 1)
                .orderByAsc(ScenicSpot::getSortOrder).orderByDesc(ScenicSpot::getId)));
    }

    /** 名人列表 */
    @GetMapping("/celebrities")
    public Result<List<Celebrity>> celebrities() {
        return Result.success(celebrityService.list(new LambdaQueryWrapper<Celebrity>()
                .eq(Celebrity::getStatus, 1)
                .orderByAsc(Celebrity::getSortOrder).orderByDesc(Celebrity::getId)));
    }

    /** 人文列表 */
    @GetMapping("/cultures")
    public Result<List<Culture>> cultures() {
        return Result.success(cultureService.list(new LambdaQueryWrapper<Culture>()
                .eq(Culture::getStatus, 1)
                .orderByAsc(Culture::getSortOrder).orderByDesc(Culture::getId)));
    }

    /** 母校列表 */
    @GetMapping("/universities")
    public Result<List<University>> universities() {
        return Result.success(universityService.list(new LambdaQueryWrapper<University>()
                .eq(University::getStatus, 1).orderByAsc(University::getId)));
    }

    /** 兴趣爱好列表 */
    @GetMapping("/hobbies")
    public Result<List<Hobby>> hobbies() {
        return Result.success(hobbyService.list(new LambdaQueryWrapper<Hobby>()
                .eq(Hobby::getStatus, 1).orderByAsc(Hobby::getSortOrder)));
    }

    /** 友情链接 */
    @GetMapping("/links")
    public Result<List<FriendLink>> links() {
        return Result.success(friendLinkService.list(new LambdaQueryWrapper<FriendLink>()
                .eq(FriendLink::getStatus, 1).orderByAsc(FriendLink::getSortOrder)));
    }

    /** 站点配置（键值对） */
    @GetMapping("/config")
    public Result<Map<String, String>> config() {
        return Result.success(configMap());
    }

    private Map<String, String> configMap() {
        return siteConfigService.list().stream()
                .filter(item -> item.getConfigKey() != null)
                .collect(Collectors.toMap(SiteConfig::getConfigKey,
                        item -> item.getConfigValue() == null ? "" : item.getConfigValue(),
                        (a, b) -> a, LinkedHashMap::new));
    }
}
