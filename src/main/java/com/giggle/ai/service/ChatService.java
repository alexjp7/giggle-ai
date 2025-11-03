package com.giggle.ai.service;

import com.giggle.ai.model.message.ChatResponseMessage;
import com.giggle.ai.model.MessageInput;
import reactor.core.publisher.Flux;

public interface ChatService
{
    Flux<ChatResponseMessage> stream(MessageInput messageInput);
}
