package pl.zankowski.iextrading4j.hist.api.message.trading;

import java.util.Arrays;
import java.util.Objects;
import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

public class TradeMessage extends AbstractMessage implements TopsMessage, DeepMessage, DeepPlusMessage {

    public static final int TOPS15_LENGTH = 42;
    public static final int TOPS16_LENGTH = 38;

    private final byte saleConditionFlag;
    private final long timestamp;
    private final String symbol;
    private final int size;
    private final Price price;
    private final long tradeID;

    private TradeMessage(
            final MessageTypeCode messageType,
            final byte saleConditionFlag,
            final long timestamp,
            final String symbol,
            final int size,
            final Price price,
            final long tradeID) {
        super(messageType);
        this.saleConditionFlag = saleConditionFlag;
        this.timestamp = timestamp;
        this.symbol = symbol;
        this.size = size;
        this.price = price;
        this.tradeID = tradeID;
    }

    public static TradeMessage createIEXMessage(final MessageTypeCode messageType, final byte[] bytes) {
        final byte saleConditionFlag = bytes[1];
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        final int size = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 18, 22));
        final Price price = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 22, 30));
        final long tradeID = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 30, 38));

        return new TradeMessage(messageType, saleConditionFlag, timestamp, symbol, size, price, tradeID);
    }

    public boolean isISO() {
        return (saleConditionFlag & 0x80) != 0;
    }

    public boolean isExtendedHoursTrade() {
        return (saleConditionFlag & 0x40) != 0;
    }

    public boolean isOddLotTrade() {
        return (saleConditionFlag & 0x20) != 0;
    }

    public boolean isNotTradeThrough() {
        return (saleConditionFlag & 0x10) != 0;
    }

    public boolean isSinglePriceCrossTrade() {
        return (saleConditionFlag & 0x08) != 0;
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

    public int getSize() {
        return size;
    }

    public Price getPrice() {
        return price;
    }

    public long getTradeID() {
        return tradeID;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final TradeMessage that = (TradeMessage) o;
        return timestamp == that.timestamp
                && size == that.size
                && tradeID == that.tradeID
                && saleConditionFlag == that.saleConditionFlag
                && Objects.equals(symbol, that.symbol)
                && Objects.equals(price, that.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), saleConditionFlag, timestamp, symbol, size, price, tradeID);
    }

    @Override
    public String toString() {
        return "TradeMessage{" + "saleConditionFlag="
                + saleConditionFlag + ", timestamp="
                + timestamp + ", symbol='"
                + symbol + '\'' + ", size="
                + Integer.toUnsignedString(size) + ", price="
                + price + ", tradeID="
                + tradeID + "} "
                + super.toString();
    }
}
