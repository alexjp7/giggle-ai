package com.giggle.ai.service;

import com.giggle.ai.model.MessageInput;
import com.giggle.ai.model.message.ChatResponseMessage;
import com.giggle.ai.model.message.EndOfStream;
import com.giggle.ai.model.message.TextResponse;
import com.giggle.ai.tools.GiggleTools;

import lombok.extern.log4j.Log4j2;

import org.springframework.ai.bedrock.converse.BedrockChatOptions;
import org.springframework.ai.bedrock.converse.BedrockProxyChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.model.tool.ToolCallingManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
@Log4j2
public class ChatServiceImpl implements ChatService
{
    private final ChatClient chatClient;

    public ChatServiceImpl(@Value("${bedrock-model}")String modelId)
    {

		BedrockProxyChatModel bedrockChatModel = BedrockProxyChatModel.builder()
				.toolCallingManager(ToolCallingManager.builder().build())
				.build();

		this.chatClient = ChatClient.builder(bedrockChatModel)
				.defaultOptions( BedrockChatOptions.builder().model(modelId).build())
				.build();
    }

    @Override
    public Flux<ChatResponseMessage> stream(MessageInput messageInput)
    {
        log.info("Stream called with message: {}", messageInput.getMessage());
        // Main text stream
        Flux<TextResponse> textResponse = chatClient.prompt()
				.tools(new GiggleTools())
                .user(messageInput.getMessage())
                .stream().content()
                .map(message -> TextResponse.builder().textChunk(message).build());

        //
        return Flux.concat(textResponse, Flux.just(EndOfStream.message()));
    }
}
