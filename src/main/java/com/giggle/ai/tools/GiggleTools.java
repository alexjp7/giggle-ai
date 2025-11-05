package com.giggle.ai.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import lombok.extern.log4j.Log4j2;

/**
 *
 * @author alex.perceval
 */
@Service
@Log4j2
public class GiggleTools
{
	@Tool(description = "Gets the current temperature for a given city.")
	public String getWeatherForCiy(@ToolParam(description = "The canonical name of a city") String cityName)
	{
		log.info("Gets the current temperature for a city: {}", cityName);
		return switch (cityName)
		{
			case "Sydney" -> "10.5C";
			case "Melbourne" -> "15.5C";
			default -> "Couldn't find city";
		};

	}
}
