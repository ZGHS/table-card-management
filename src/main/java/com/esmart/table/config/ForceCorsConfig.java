package com.esmart.table.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class ForceCorsConfig {

    @Bean
    public CorsFilter corsFilter() {
     // 1. 新建纯净的配置对象，不继承任何默认值
        CorsConfiguration config = new CorsConfiguration();

        // 2. 绝对不使用 *，显式写全所有允许的源、方法、头
        // 允许的源（只加具体地址，无通配符）
        config.addAllowedOriginPattern("http://localhost:3000");
        config.addAllowedOriginPattern("http://127.0.0.1:3000");
        // 允许的方法（显式写全，不用 CorsConfiguration.ALL）
        config.addAllowedMethod("GET");
        config.addAllowedMethod("POST");
        config.addAllowedMethod("PUT");
        config.addAllowedMethod("DELETE");
        config.addAllowedMethod("OPTIONS");
        // 允许的请求头（显式写常用头，不写 *）
        config.addAllowedHeader("Content-Type");
        config.addAllowedHeader("Authorization");
        config.addAllowedHeader("Accept");
        // 允许携带凭证
        config.setAllowCredentials(true);
        // 预检有效期
        config.setMaxAge(3600L);

        // 3. 应用到所有路径，确保覆盖所有接口
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}
