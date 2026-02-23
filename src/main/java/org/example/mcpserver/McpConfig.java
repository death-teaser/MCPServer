package org.example.mcpserver;

import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class McpConfig {

    @Bean
    public MethodToolCallbackProvider toolCallbackProvider(CalculatorService calculatorService, SignalService signalService) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(calculatorService, signalService)
                .build();
    }
}
