package com.ccx58.hrsys_ssm.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("员工管理系统 API 文档")
                        .version("1.0")
                        .description("HR 系统员工模块 Web 接口文档 - 陈楚欣 24102011158")
                        .contact(new Contact()
                                .name("陈楚欣")
                                .email("24102011158")));
    }
}
