package com.giggle.ai.controllers;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.giggle.ai.model.MessageInput;
import com.giggle.ai.model.message.ChatResponseMessage;
import com.giggle.ai.service.ChatService;

import reactor.core.publisher.Flux;

@RestController("/chat")
public class ChatClientController
{
	private final ChatService chatService;

	public ChatClientController(ChatService chatService)
	{
		this.chatService = chatService;
	}

	@GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
	public Flux<ChatResponseMessage> chat(@RequestParam(name = "message") String message)
	{
		MessageInput messageInput = MessageInput.builder()
				.message(message)
				.build();

		return chatService.stream(messageInput);
	}
}
