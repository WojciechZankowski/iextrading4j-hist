package pl.zankowski.iextrading4j.hist.api.message;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Segment<M extends Message> {

    private final MessageHeader messageHeader;
    private final List<M> messages;

    protected Segment(
            final MessageHeader messageHeader,
            final List<M> messages) {
        this.messageHeader = messageHeader;
        this.messages = new ArrayList<>(messages);
    }

    public MessageHeader getMessageHeader() {
        return messageHeader;
    }

    public List<M> getMessages() {
        return new ArrayList<>(messages);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Segment<?> that = (Segment<?>) o;
        return Objects.equals(messageHeader, that.messageHeader) &&
                Objects.equals(messages, that.messages);
    }

    @Override
    public int hashCode() {
        return Objects.hash(messageHeader, messages);
    }

    @Override
    public String toString() {
        return "Segment{" +
                "messageHeader=" + messageHeader +
                ", messages=" + messages +
                '}';
    }
}
