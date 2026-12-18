package com.dayu.site.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.common.Result;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;
import java.util.List;

/**
 * 后台通用增删改查控制器。
 * 所有后台资源控制器都继承本类，复用分页查询、新增、修改、删除逻辑，
 * 子类只需提供对应的 Service、可搜索字段和排序规则。
 */
public abstract class BaseCrudController<T> {

    /** 子类提供具体实体的 Service */
    protected abstract IService<T> service();

    /** 参与关键字模糊搜索的字段（数据库列名） */
    protected String[] keywordColumns() {
        return new String[0];
    }

    /** 默认排序规则 */
    protected void applyOrder(QueryWrapper<T> queryWrapper) {
        queryWrapper.orderByDesc("id");
    }

    /** 保存前的钩子，子类可用于密码加密、时间填充等 */
    protected void beforeSave(T entity, boolean isUpdate) {
    }

    /** 分页查询 */
    @GetMapping
    public Result<Page<T>> page(@RequestParam(defaultValue = "1") long page,
                                @RequestParam(defaultValue = "10") long size,
                                @RequestParam(required = false) String keyword) {
        Page<T> pageParam = new Page<>(Math.max(page, 1), Math.min(Math.max(size, 1), 100));
        QueryWrapper<T> queryWrapper = new QueryWrapper<>();
        String[] columns = keywordColumns();
        if (StringUtils.hasText(keyword) && columns.length > 0) {
            String kw = keyword.trim();
            queryWrapper.and(wrapper -> {
                for (int i = 0; i < columns.length; i++) {
                    if (i == 0) {
                        wrapper.like(columns[i], kw);
                    } else {
                        wrapper.or().like(columns[i], kw);
                    }
                }
            });
        }
        applyOrder(queryWrapper);
        return Result.success(service().page(pageParam, queryWrapper));
    }

    /** 详情 */
    @GetMapping("/{id}")
    public Result<T> detail(@PathVariable Long id) {
        T entity = service().getById(id);
        if (entity == null) {
            return Result.error(404, "记录不存在");
        }
        return Result.success(entity);
    }

    /** 新增 */
    @PostMapping
    public Result<T> create(@RequestBody T entity) {
        beforeSave(entity, false);
        service().save(entity);
        return Result.success("新增成功", entity);
    }

    /** 修改 */
    @PutMapping("/{id}")
    public Result<T> update(@PathVariable Long id, @RequestBody T entity) {
        beforeSave(entity, true);
        setEntityId(entity, id);
        service().updateById(entity);
        return Result.success("修改成功", entity);
    }

    /** 删除 */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        service().removeById(id);
        return Result.success("删除成功", null);
    }

    /** 批量删除 */
    @DeleteMapping("/batch/{ids}")
    public Result<Void> deleteBatch(@PathVariable String ids) {
        List<Long> idList = Arrays.stream(ids.split(","))
                .filter(StringUtils::hasText)
                .map(Long::valueOf)
                .toList();
        service().removeByIds(idList);
        return Result.success("批量删除成功", null);
    }

    /** 通过反射设置主键，避免为每个实体重复编写 */
    private void setEntityId(T entity, Long id) {
        try {
            entity.getClass().getMethod("setId", Long.class).invoke(entity, id);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("实体缺少 setId 方法", e);
        }
    }
}
