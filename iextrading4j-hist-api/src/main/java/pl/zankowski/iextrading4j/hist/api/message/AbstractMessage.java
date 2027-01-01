package pl.zankowski.iextrading4j.hist.api.message;

import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;

import java.util.Objects;

public abstract class AbstractMessage implements Message {

    private final MessageTypeCode messageType;

    protected AbstractMessage(final MessageTypeCode messageType) {
        this.messageType = messageType;
    }

    @Override
    public MessageTypeCode getMessageType() {
        return messageType;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final AbstractMessage that = (AbstractMessage) o;
        return messageType == that.messageType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(messageType);
    }

    @Override
    public String toString() {
        return "Message{" +
                "messageType=" + messageType +
                '}';
    }
}
