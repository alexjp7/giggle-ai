package com.giggle.ai.model.message;


import lombok.Builder;
import lombok.Getter;

@Builder
public class TextResponse implements ChatResponseMessage
{
    @Getter
    private String textChunk;

    @Override
    public ChatMessageType getType()
    {
        return ChatMessageType.TEXT_EVENT;
    }
}
