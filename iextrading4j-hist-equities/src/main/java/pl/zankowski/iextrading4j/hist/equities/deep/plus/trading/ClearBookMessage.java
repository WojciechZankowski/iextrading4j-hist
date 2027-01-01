package pl.zankowski.iextrading4j.hist.equities.deep.plus.trading;

import pl.zankowski.iextrading4j.hist.api.message.Message;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.DeepPlusMessageType;

import java.util.Arrays;

public class ClearBookMessage extends Message {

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

    public long getTimestamp() { return timestamp; }
    public String getSymbol() { return symbol; }
}
