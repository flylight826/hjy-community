package com.msb.hjycommunity.framework.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Collections;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午8:06
 * @Description com.msb.hjycommunity.framework.config
 */
@Configuration
public class ResourcesConfig {
    /**
     * 跨域配置
     */
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

        CorsConfiguration config = new CorsConfiguration();
        // 允许凭证
        config.setAllowCredentials(true);

        // 设置访问源地址
        config.addAllowedOriginPattern("*");
        //config.setAllowedOriginPatterns(Collections.singletonList("*"));

        // 设置访问源请求头
        config.addAllowedHeader(CorsConfiguration.ALL);

        // 设置访问源请求方法
        config.addAllowedMethod(CorsConfiguration.ALL);

        // 对接口配置跨域设置
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
