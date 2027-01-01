package pl.zankowski.iextrading4j.hist.api.message.trading;

import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.trading.field.PriceType;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

import java.util.Arrays;
import java.util.Objects;

import static pl.zankowski.iextrading4j.hist.api.CommonMessageType.OFFICIAL_PRICE_MESSAGE;

public class OfficialPriceMessage extends AbstractMessage implements TopsMessage, DeepMessage {

    public static final int LENGTH = 26;

    private final PriceType priceType;
    private final long timestamp;
    private final String symbol;
    private final Price officialPrice;

    private OfficialPriceMessage(
            final PriceType priceType,
            final long timestamp,
            final String symbol,
            final Price officialPrice) {
        super(OFFICIAL_PRICE_MESSAGE);
        this.priceType = priceType;
        this.timestamp = timestamp;
        this.symbol = symbol;
        this.officialPrice = officialPrice;
    }

    public static OfficialPriceMessage createIEXMessage(final byte[] bytes) {
        final PriceType priceType = PriceType.getPriceType(bytes[1]);
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        final Price price = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 18, 26));

        return new OfficialPriceMessage(priceType, timestamp, symbol, price);
    }

    public PriceType getPriceType() {
        return priceType;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    public Price getOfficialPrice() {
        return officialPrice;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final OfficialPriceMessage that = (OfficialPriceMessage) o;
        return timestamp == that.timestamp &&
                priceType == that.priceType &&
                Objects.equals(symbol, that.symbol) &&
                Objects.equals(officialPrice, that.officialPrice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), priceType, timestamp, symbol, officialPrice);
    }

    @Override
    public String toString() {
        return "OfficialPriceMessage{" +
                "priceType=" + priceType +
                ", timestamp=" + timestamp +
                ", symbol='" + symbol + '\'' +
                ", officialPrice=" + officialPrice +
                "} " + super.toString();
    }
}
