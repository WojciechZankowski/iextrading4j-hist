package pl.zankowski.iextrading4j.hist.equities.deep.administrative;

import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;
import pl.zankowski.iextrading4j.hist.equities.deep.administrative.field.SecurityEvent;

import java.util.Arrays;
import java.util.Objects;

import static pl.zankowski.iextrading4j.hist.api.CommonMessageType.SECURITY_EVENT;

public class SecurityEventMessage extends AbstractMessage implements DeepMessage, DeepPlusMessage {

    public static final int LENGTH = 18;

    private final SecurityEvent securityEvent;
    private final long timestamp;
    private final String symbol;

    private SecurityEventMessage(
            final SecurityEvent securityEvent,
            final long timestamp,
            final String symbol) {
        super(SECURITY_EVENT);
        this.securityEvent = securityEvent;
        this.timestamp = timestamp;
        this.symbol = symbol;
    }

    public static SecurityEventMessage createIEXMessage(final byte[] bytes) {
        final SecurityEvent iexSecurityEvent = SecurityEvent.getSecurityEvent(bytes[1]);
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));

        return new SecurityEventMessage(iexSecurityEvent, timestamp, symbol);
    }

    public SecurityEvent getSecurityEvent() {
        return securityEvent;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final SecurityEventMessage that = (SecurityEventMessage) o;
        return timestamp == that.timestamp &&
                securityEvent == that.securityEvent &&
                Objects.equals(symbol, that.symbol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), securityEvent, timestamp, symbol);
    }

    @Override
    public String toString() {
        return "SecurityEventMessage{" +
                "securityEvent=" + securityEvent +
                ", timestamp=" + timestamp +
                ", symbol='" + symbol + '\'' +
                "} " + super.toString();
    }
}
