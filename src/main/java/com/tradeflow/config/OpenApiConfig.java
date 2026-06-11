package com.tradeflow.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean OpenAPI tradeFlowOpenApi() { return new OpenAPI().info(new Info().title("TradeFlow CRM API").version("v1").description("外贸 CRM + 订单跟进 + 任务管理 + 利润分析 API")); }
}
