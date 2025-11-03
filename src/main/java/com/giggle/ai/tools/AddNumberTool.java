package com.giggle.ai.tools;

import lombok.extern.log4j.Log4j2;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class AddNumberTool
{
    @Tool(description = "Adds two numbers")
    float add(@ToolParam(description ="The first number" ) float a,
              @ToolParam(description= "The second number") float b)
    {
        log.info("Adding {} and {}", a, b);
        return a + b;
    }
}
