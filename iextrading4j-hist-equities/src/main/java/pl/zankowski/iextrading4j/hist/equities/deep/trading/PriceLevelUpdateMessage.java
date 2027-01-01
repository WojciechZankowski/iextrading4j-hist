package pl.zankowski.iextrading4j.hist.equities.deep.trading;

import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;
import pl.zankowski.iextrading4j.hist.equities.deep.trading.field.EventFlag;

import java.util.Arrays;
import java.util.Objects;

public class PriceLevelUpdateMessage extends AbstractMessage implements DeepMessage {

    public static final int LENGTH = 30;

    private final EventFlag eventFlag;
    private final long timestamp;
    private final String symbol;
    private final int size;
    private final Price price;

    private PriceLevelUpdateMessage(
            final MessageTypeCode messageType,
            final EventFlag eventFlag,
            final long timestamp,
            final String symbol,
            final int size,
            final Price price) {
        super(messageType);
        this.eventFlag = eventFlag;
        this.timestamp = timestamp;
        this.symbol = symbol;
        this.size = size;
        this.price = price;
    }

    public static PriceLevelUpdateMessage createIEXMessage(final MessageTypeCode messageType, final byte[] bytes) {
        final EventFlag eventFlag = EventFlag.getEventFlag(bytes[1]);
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        final int size = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 18, 22));
        final Price price = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 22, 30));

        return new PriceLevelUpdateMessage(messageType, eventFlag, timestamp, symbol, size, price);
    }

    public EventFlag getEventFlag() {
        return eventFlag;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getSymbol() {
        return symbol;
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
        final PriceLevelUpdateMessage that = (PriceLevelUpdateMessage) o;
        return timestamp == that.timestamp &&
                size == that.size &&
                eventFlag == that.eventFlag &&
                Objects.equals(symbol, that.symbol) &&
                Objects.equals(price, that.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), eventFlag, timestamp, symbol, size, price);
    }

    @Override
    public String toString() {
        return "PriceLevelUpdateMessage{" +
                "eventFlag=" + eventFlag +
                ", timestamp=" + timestamp +
                ", symbol='" + symbol + '\'' +
                ", size=" + size +
                ", price=" + price +
                "} " + super.toString();
    }
}
