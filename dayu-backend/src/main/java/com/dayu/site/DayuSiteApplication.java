package com.dayu.site;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 我的家乡·江西大余 个人网站系统启动类
 */
@SpringBootApplication
@MapperScan("com.dayu.site.mapper")
public class DayuSiteApplication {

    public static void main(String[] args) {
        SpringApplication.run(DayuSiteApplication.class, args);
        System.out.println("""
                ------------------------------------------------------------
                  大余个人网站后端启动成功！
                  接口地址: http://localhost:8080/api
                  后台账号: admin / 123456
                ------------------------------------------------------------
                """);
    }
}
