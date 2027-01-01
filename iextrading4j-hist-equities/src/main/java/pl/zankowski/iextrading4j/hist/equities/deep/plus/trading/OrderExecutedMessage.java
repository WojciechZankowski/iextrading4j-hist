package pl.zankowski.iextrading4j.hist.equities.deep.plus.trading;

import java.util.Arrays;
import java.util.Objects;
import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.DeepPlusMessageType;

public class OrderExecutedMessage extends AbstractMessage implements DeepPlusMessage {

    public static final int LENGTH = 46;

    private final byte saleConditionFlag;
    private final long timestamp;
    private final String symbol;
    private final long orderId;
    private final int size;
    private final Price price;
    private final long tradeId;

    private OrderExecutedMessage(
            final MessageTypeCode messageType,
            final byte saleConditionFlag,
            final long timestamp,
            final String symbol,
            final long orderId,
            final int size,
            final Price price,
            final long tradeId) {
        super(messageType);
        this.saleConditionFlag = saleConditionFlag;
        this.timestamp = timestamp;
        this.symbol = symbol;
        this.orderId = orderId;
        this.size = size;
        this.price = price;
        this.tradeId = tradeId;
    }

    public static OrderExecutedMessage createIEXMessage(final byte[] bytes) {
        final byte saleConditionFlag = bytes[1];
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        final long orderId = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 18, 26));
        final int size = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 26, 30));
        final Price price = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 30, 38));
        final long tradeId = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 38, 46));
        return new OrderExecutedMessage(
                DeepPlusMessageType.ORDER_EXECUTED,
                saleConditionFlag,
                timestamp,
                symbol,
                orderId,
                size,
                price,
                tradeId);
    }

    public byte getSaleConditionFlag() {
        return saleConditionFlag;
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

    public long getTradeId() {
        return tradeId;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final OrderExecutedMessage that = (OrderExecutedMessage) o;
        return saleConditionFlag == that.saleConditionFlag
                && timestamp == that.timestamp
                && orderId == that.orderId
                && size == that.size
                && tradeId == that.tradeId
                && Objects.equals(symbol, that.symbol)
                && Objects.equals(price, that.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), saleConditionFlag, timestamp, symbol, orderId, size, price, tradeId);
    }

    @Override
    public String toString() {
        return "OrderExecutedMessage{" + "saleConditionFlag="
                + saleConditionFlag + ", timestamp="
                + timestamp + ", symbol='"
                + symbol + '\'' + ", orderId="
                + orderId + ", size="
                + Integer.toUnsignedString(size) + ", price="
                + price + ", tradeId="
                + tradeId + "} "
                + super.toString();
    }
}
