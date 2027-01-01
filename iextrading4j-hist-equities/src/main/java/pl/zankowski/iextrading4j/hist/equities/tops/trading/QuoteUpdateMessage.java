package pl.zankowski.iextrading4j.hist.equities.tops.trading;

import pl.zankowski.iextrading4j.hist.api.exception.MessageException;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

import java.util.Arrays;
import java.util.Objects;

import static pl.zankowski.iextrading4j.hist.equities.tops.TopsMessageType.QUOTE_UPDATE;

public class QuoteUpdateMessage extends AbstractMessage implements TopsMessage {

    public static final int LENGTH = 42;

    private final byte flag;
    private final long timestamp;
    private final String symbol;
    private final int bidSize;
    private final Price bidPrice;
    private final Price askPrice;
    private final int askSize;

    private QuoteUpdateMessage(
            final byte flag,
            final long timestamp,
            final String symbol,
            final int bidSize,
            final Price bidPrice,
            final Price askPrice,
            final int askSize) {
        super(QUOTE_UPDATE);
        this.flag = flag;
        this.timestamp = timestamp;
        this.symbol = symbol;
        this.bidSize = bidSize;
        this.bidPrice = bidPrice;
        this.askPrice = askPrice;
        this.askSize = askSize;
    }

    public static QuoteUpdateMessage createIEXMessage(final byte[] bytes) {
        if (bytes == null) {
            throw new MessageException(QuoteUpdateMessage.class, LENGTH);
        }
        if (bytes.length != LENGTH) {
            throw new MessageException(QuoteUpdateMessage.class, LENGTH);
        }
        final byte flag = bytes[1];
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        final int bidSize = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 18, 22));
        final Price bidPrice = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 22, 30));
        final Price askPrice = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 30, 38));
        final int askSize = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 38, 42));

        return new QuoteUpdateMessage(flag, timestamp, symbol, bidSize, bidPrice, askPrice, askSize);
    }

    public boolean isHalted() {
        return (flag & 0x80) != 0;
    }

    public boolean isPrePostMarketSession() {
        return (flag & 0x40) != 0;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getBidSize() {
        return bidSize;
    }

    public Price getBidPrice() {
        return bidPrice;
    }

    public Price getAskPrice() {
        return askPrice;
    }

    public int getAskSize() {
        return askSize;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final QuoteUpdateMessage that = (QuoteUpdateMessage) o;
        return timestamp == that.timestamp &&
                bidSize == that.bidSize &&
                askSize == that.askSize &&
                flag == that.flag &&
                Objects.equals(symbol, that.symbol) &&
                Objects.equals(bidPrice, that.bidPrice) &&
                Objects.equals(askPrice, that.askPrice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), flag, timestamp, symbol, bidSize, bidPrice, askPrice, askSize);
    }

    @Override
    public String toString() {
        return "QuoteUpdateMessage{" +
                "flag=" + flag +
                ", timestamp=" + timestamp +
                ", symbol='" + symbol + '\'' +
                ", bidSize=" + bidSize +
                ", bidPrice=" + bidPrice +
                ", askPrice=" + askPrice +
                ", askSize=" + askSize +
                "} " + super.toString();
    }
}
