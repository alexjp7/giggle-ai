package com.giggle.ai;

import com.giggle.ai.tools.AddNumberTool;
import com.giggle.ai.tools.WeatherTool;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GiggleAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(GiggleAiApplication.class, args);
	}


    @Bean
    ToolCallbackProvider toolCallbackProvider(AddNumberTool addNumberTool,
                                              WeatherTool weatherTool)
    {
        return MethodToolCallbackProvider.builder()
                .toolObjects(addNumberTool,weatherTool).build();
    }
}
