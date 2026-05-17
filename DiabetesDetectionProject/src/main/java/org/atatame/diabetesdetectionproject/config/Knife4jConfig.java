package org.atatame.diabetesdetectionproject.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfig {

    @Bean
    public OpenAPI openAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("糖尿病预测系统")
                        .version("1.0")
                        .description("DDP接口文档")
                        .contact(new Contact().name("atatame").email("10086@gmail.com")));
    }

    @Bean
    public GroupedOpenApi loginApi(){
         return GroupedOpenApi.builder().group("登录").pathsToMatch("/login/**").build();
    }

    @Bean
    public GroupedOpenApi functionAp1i(){
        return GroupedOpenApi.builder().group("菜单").pathsToMatch("/function/**").build();
    }

    @Bean
    public GroupedOpenApi functionApi2(){
        return GroupedOpenApi.builder().group("用户管理").pathsToMatch("/user/**").build();
    }

    @Bean
    public GroupedOpenApi functionApi3(){
        return GroupedOpenApi.builder().group("令牌").pathsToMatch("/token/**").build();
    }

    @Bean
    public GroupedOpenApi functionApi4(){
        return GroupedOpenApi.builder().group("健康").pathsToMatch("/health/**").build();
    }
}
