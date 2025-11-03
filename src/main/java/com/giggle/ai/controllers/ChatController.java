package com.giggle.ai.controllers;

import com.giggle.ai.model.MessageInput;
import com.giggle.ai.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController("/chat")
public class ChatController
{
    private final ChatService chatService;



    public ChatController(ChatService chatService)
    {
        this.chatService = chatService;
    }

    @GetMapping("/stream")
    public SseEmitter chat(@RequestParam(name="message") String message)
    {
        SseEmitter emitter = new SseEmitter();
        MessageInput messageInput = MessageInput.builder()
                .message(message)
                .build();

        chatService.stream(messageInput).subscribe(data ->
                {
                    try
                    {
                        emitter.send(data);
                    } catch (Exception e)
                    {
                        emitter.completeWithError(e);
                    }
                },
                emitter::completeWithError,
                emitter::complete
        );

        return emitter;
    }
}
