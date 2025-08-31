package com.codersim.mcp.server.config;

import com.codersim.mcp.server.service.CalculatorService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author： yijun
 * @DATE: 2025/8/31 15:55
 * @Description
 *
 */
@Configuration
public class CalculatorToolConfig {
    /**
     * 注册计算器工具
     *
     * @return
     */
    @Bean
    public ToolCallbackProvider calculatorTools(CalculatorService calculator) {
        return MethodToolCallbackProvider.builder().toolObjects(calculator).build();
    }
}
