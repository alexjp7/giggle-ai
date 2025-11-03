package com.giggle.ai.service;

import com.giggle.ai.model.MessageInput;
import com.giggle.ai.model.message.ChatResponseMessage;
import com.giggle.ai.model.message.EndOfStream;
import com.giggle.ai.model.message.TextResponse;
import com.giggle.ai.tools.AddNumberTool;
import com.giggle.ai.tools.WeatherTool;
import lombok.extern.log4j.Log4j2;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.ai.ollama.api.OllamaOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
@Log4j2
public class ChatServiceImpl implements ChatService
{
    private ChatClient chatClient;

    public ChatServiceImpl(ChatClient.Builder chatClientBuilder)
    {
        this.chatClient = chatClientBuilder
                .build();
    }

    @Override
    public Flux<ChatResponseMessage> stream(MessageInput messageInput)
    {
        log.info("Stream called with message: {}", messageInput.getMessage());
        // Main text stream
        Flux<TextResponse> textResponse = chatClient.prompt()
                .tools(new WeatherTool())
                .user(messageInput.getMessage())
                .stream().content()
                .map(message -> TextResponse.builder().textChunk(message).build());

        //
        return Flux.concat(textResponse, Flux.just(EndOfStream.message()));
    }
}
