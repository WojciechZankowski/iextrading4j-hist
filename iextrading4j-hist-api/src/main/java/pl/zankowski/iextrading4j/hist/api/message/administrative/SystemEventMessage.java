package pl.zankowski.iextrading4j.hist.api.message.administrative;

import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.SystemEvent;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

import java.util.Arrays;
import java.util.Objects;

import static pl.zankowski.iextrading4j.hist.api.CommonMessageType.SYSTEM_EVENT;

public class SystemEventMessage extends AbstractMessage implements TopsMessage, DeepMessage, DeepPlusMessage {

    public static final int LENGTH = 10;

    private final SystemEvent systemEvent;
    private final long timestamp;

    private SystemEventMessage(
            final SystemEvent systemEvent,
            final long timestamp) {
        super(SYSTEM_EVENT);
        this.systemEvent = systemEvent;
        this.timestamp = timestamp;
    }

    public static SystemEventMessage createIEXMessage(final byte[] bytes) {
        final SystemEvent systemEvent = SystemEvent.getSystemEvent(bytes[1]);
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));

        return new SystemEventMessage(systemEvent, timestamp);
    }

    public SystemEvent getSystemEvent() {
        return systemEvent;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final SystemEventMessage that = (SystemEventMessage) o;
        return timestamp == that.timestamp &&
                systemEvent == that.systemEvent;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), systemEvent, timestamp);
    }

    @Override
    public String toString() {
        return "SystemEventMessage{" +
                "systemEvent=" + systemEvent +
                ", timestamp=" + timestamp +
                "} " + super.toString();
    }
}
