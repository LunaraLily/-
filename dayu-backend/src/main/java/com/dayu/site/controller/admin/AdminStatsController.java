package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.dayu.site.common.Result;
import com.dayu.site.entity.News;
import com.dayu.site.service.BannerService;
import com.dayu.site.service.CelebrityService;
import com.dayu.site.service.CultureService;
import com.dayu.site.service.FoodService;
import com.dayu.site.service.HobbyService;
import com.dayu.site.service.MessageService;
import com.dayu.site.service.NewsService;
import com.dayu.site.service.ScenicSpotService;
import com.dayu.site.service.UniversityService;
import com.dayu.site.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * 后台仪表盘统计接口
 */
@RestController
@RequestMapping("/api/admin/stats")
public class AdminStatsController {

    private final NewsService newsService;
    private final FoodService foodService;
    private final ScenicSpotService scenicService;
    private final CelebrityService celebrityService;
    private final CultureService cultureService;
    private final UniversityService universityService;
    private final HobbyService hobbyService;
    private final UserService userService;
    private final MessageService messageService;
    private final BannerService bannerService;

    public AdminStatsController(NewsService newsService, FoodService foodService,
                                ScenicSpotService scenicService, CelebrityService celebrityService,
                                CultureService cultureService, UniversityService universityService,
                                HobbyService hobbyService, UserService userService,
                                MessageService messageService, BannerService bannerService) {
        this.newsService = newsService;
        this.foodService = foodService;
        this.scenicService = scenicService;
        this.celebrityService = celebrityService;
        this.cultureService = cultureService;
        this.universityService = universityService;
        this.hobbyService = hobbyService;
        this.userService = userService;
        this.messageService = messageService;
        this.bannerService = bannerService;
    }

    /** 数据总览 */
    @GetMapping("/overview")
    public Result<Map<String, Object>> overview() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("newsCount", newsService.count());
        data.put("foodCount", foodService.count());
        data.put("scenicCount", scenicService.count());
        data.put("celebrityCount", celebrityService.count());
        data.put("cultureCount", cultureService.count());
        data.put("universityCount", universityService.count());
        data.put("hobbyCount", hobbyService.count());
        data.put("userCount", userService.count());
        data.put("messageCount", messageService.count());
        data.put("bannerCount", bannerService.count());
        data.put("totalViews", totalViews());
        return Result.success(data);
    }

    /** 新闻栏目分布（饼图） */
    @GetMapping("/news-category")
    public Result<List<Map<String, Object>>> newsCategory() {
        Map<String, Long> counter = new TreeMap<>();
        newsService.list(new QueryWrapper<News>().select("category")).forEach(news -> {
            String category = news.getCategory() == null ? "未分类" : news.getCategory();
            counter.merge(category, 1L, Long::sum);
        });
        List<Map<String, Object>> result = new ArrayList<>();
        counter.forEach((name, value) -> result.add(Map.of("name", name, "value", value)));
        return Result.success(result);
    }

    /** 新闻阅读量排行（柱状图） */
    @GetMapping("/news-views")
    public Result<List<Map<String, Object>>> newsViews() {
        List<Map<String, Object>> result = new ArrayList<>();
        newsService.list(new QueryWrapper<News>().select("title", "views")
                        .eq("status", 1).orderByDesc("views").last("LIMIT 8"))
                .forEach(news -> result.add(Map.of(
                        "name", news.getTitle(),
                        "value", news.getViews() == null ? 0 : news.getViews())));
        return Result.success(result);
    }

    /** 近 6 个月留言趋势（折线图） */
    @GetMapping("/message-trend")
    public Result<Map<String, Object>> messageTrend() {
        DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
        YearMonth start = YearMonth.now().minusMonths(5);

        Map<String, Integer> counter = new LinkedHashMap<>();
        for (int i = 0; i < 6; i++) {
            counter.put(start.plusMonths(i).format(monthFormatter), 0);
        }
        for (var message : messageService.list(new QueryWrapper<com.dayu.site.entity.Message>()
                .select("created_at").ge("created_at", start.atDay(1).atStartOfDay()))) {
            LocalDateTime createdAt = message.getCreatedAt();
            if (createdAt == null) {
                continue;
            }
            String key = YearMonth.from(createdAt).format(monthFormatter);
            counter.computeIfPresent(key, (k, v) -> v + 1);
        }

        Map<String, Object> data = new LinkedHashMap<>();
        data.put("labels", new ArrayList<>(counter.keySet()));
        data.put("values", new ArrayList<>(counter.values()));
        return Result.success(data);
    }

    private long totalViews() {
        return newsService.list(new QueryWrapper<News>().select("views")).stream()
                .mapToLong(news -> news.getViews() == null ? 0 : news.getViews())
                .sum();
    }
}
