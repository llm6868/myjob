package com.example.config;

import com.example.interceptors.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private LoginInterceptor loginIntercept;
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //不拦截登录、注册接口
     registry.addInterceptor(loginIntercept).excludePathPatterns("/web/login","/user/register","/admin/register","/owner/register",
             "/ws/**");
    }
}
