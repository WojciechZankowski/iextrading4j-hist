package pl.zankowski.iextrading4j.hist.equities.deep.plus.trading;

import java.util.Arrays;
import java.util.Objects;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.DeepPlusMessageType;

public class ClearBookMessage extends AbstractMessage implements DeepPlusMessage {

    public static final int LENGTH = 18;

    private final long timestamp;
    private final String symbol;

    private ClearBookMessage(final long timestamp, final String symbol) {
        super(DeepPlusMessageType.CLEAR_BOOK);
        this.timestamp = timestamp;
        this.symbol = symbol;
    }

    public static ClearBookMessage createIEXMessage(final byte[] bytes) {
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        return new ClearBookMessage(timestamp, symbol);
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
        final ClearBookMessage that = (ClearBookMessage) o;
        return timestamp == that.timestamp && Objects.equals(symbol, that.symbol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), timestamp, symbol);
    }

    @Override
    public String toString() {
        return "ClearBookMessage{" + "timestamp=" + timestamp + ", symbol='" + symbol + '\'' + "} " + super.toString();
    }
}
