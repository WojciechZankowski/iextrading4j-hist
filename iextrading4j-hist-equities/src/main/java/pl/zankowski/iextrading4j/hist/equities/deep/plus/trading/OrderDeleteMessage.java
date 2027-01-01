package pl.zankowski.iextrading4j.hist.equities.deep.plus.trading;

import java.util.Arrays;
import java.util.Objects;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.DeepPlusMessageType;

public class OrderDeleteMessage extends AbstractMessage implements DeepPlusMessage {

    public static final int LENGTH = 26;

    private final long timestamp;
    private final String symbol;
    private final long orderId;

    private OrderDeleteMessage(final long timestamp, final String symbol, final long orderId) {
        super(DeepPlusMessageType.ORDER_DELETE);
        this.timestamp = timestamp;
        this.symbol = symbol;
        this.orderId = orderId;
    }

    public static OrderDeleteMessage createIEXMessage(final byte[] bytes) {
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        final long orderId = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 18, 26));
        return new OrderDeleteMessage(timestamp, symbol, orderId);
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    public long getOrderId() {
        return orderId;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final OrderDeleteMessage that = (OrderDeleteMessage) o;
        return timestamp == that.timestamp
                && orderId == that.orderId
                && Objects.equals(symbol, that.symbol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), timestamp, symbol, orderId);
    }

    @Override
    public String toString() {
        return "OrderDeleteMessage{" + "timestamp="
                + timestamp + ", symbol='"
                + symbol + '\'' + ", orderId="
                + orderId + "} "
                + super.toString();
    }
}
