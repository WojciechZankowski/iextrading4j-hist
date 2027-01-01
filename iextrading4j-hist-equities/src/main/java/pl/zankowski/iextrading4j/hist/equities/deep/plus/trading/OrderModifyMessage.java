package pl.zankowski.iextrading4j.hist.equities.deep.plus.trading;

import java.util.Arrays;
import java.util.Objects;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.DeepPlusMessageType;

public class OrderModifyMessage extends AbstractMessage implements DeepPlusMessage {

    public static final int LENGTH = 38;

    private final byte modifyFlags;
    private final long timestamp;
    private final String symbol;
    private final long orderId;
    private final int size;
    private final Price price;

    private OrderModifyMessage(
            final byte modifyFlags,
            final long timestamp,
            final String symbol,
            final long orderId,
            final int size,
            final Price price) {
        super(DeepPlusMessageType.ORDER_MODIFY);
        this.modifyFlags = modifyFlags;
        this.timestamp = timestamp;
        this.symbol = symbol;
        this.orderId = orderId;
        this.size = size;
        this.price = price;
    }

    public static OrderModifyMessage createIEXMessage(final byte[] bytes) {
        final byte modifyFlags = bytes[1];
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        final long orderId = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 18, 26));
        final int size = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 26, 30));
        final Price price = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 30, 38));
        return new OrderModifyMessage(modifyFlags, timestamp, symbol, orderId, size, price);
    }

    public boolean maintainsPriority() {
        return (modifyFlags & 0x01) != 0;
    }

    public byte getModifyFlags() {
        return modifyFlags;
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

    public int getSize() {
        return size;
    }

    public Price getPrice() {
        return price;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final OrderModifyMessage that = (OrderModifyMessage) o;
        return modifyFlags == that.modifyFlags
                && timestamp == that.timestamp
                && orderId == that.orderId
                && size == that.size
                && Objects.equals(symbol, that.symbol)
                && Objects.equals(price, that.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), modifyFlags, timestamp, symbol, orderId, size, price);
    }

    @Override
    public String toString() {
        return "OrderModifyMessage{" + "modifyFlags="
                + modifyFlags + ", timestamp="
                + timestamp + ", symbol='"
                + symbol + '\'' + ", orderId="
                + orderId + ", size="
                + Integer.toUnsignedString(size) + ", price="
                + price + "} "
                + super.toString();
    }
}
