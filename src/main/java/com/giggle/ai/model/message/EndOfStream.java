package com.giggle.ai.model.message;

public class EndOfStream implements ChatResponseMessage
{
    private static final EndOfStream INSTANCE = new EndOfStream();

    private EndOfStream()
    {

    }

    public static EndOfStream message()
    {
        return INSTANCE;
    }

    @Override
    public ChatMessageType getType()
    {
        return ChatMessageType.END_OF_STREAM;
    }
}
