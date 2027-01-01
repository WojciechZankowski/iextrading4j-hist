package pl.zankowski.iextrading4j.hist.api.message.administrative;

import static pl.zankowski.iextrading4j.hist.api.CommonMessageType.SHORT_SALE_PRICE_TEST_STATUS;

import java.util.Arrays;
import java.util.Objects;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.Detail;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.ShortSalePriceTestStatus;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

public class ShortSalePriceTestStatusMessage extends AbstractMessage
        implements TopsMessage, DeepMessage, DeepPlusMessage {

    public static final int LENGTH = 19;

    private final ShortSalePriceTestStatus shortSalePriceTestStatus;
    private final long timestamp;
    private final String symbol;
    private final Detail detail;

    private ShortSalePriceTestStatusMessage(
            final ShortSalePriceTestStatus shortSalePriceTestStatus,
            final long timestamp,
            final String symbol,
            final Detail detail) {
        super(SHORT_SALE_PRICE_TEST_STATUS);
        this.shortSalePriceTestStatus = shortSalePriceTestStatus;
        this.timestamp = timestamp;
        this.symbol = symbol;
        this.detail = detail;
    }

    public static ShortSalePriceTestStatusMessage createIEXMessage(final byte[] bytes) {
        final ShortSalePriceTestStatus shortSalePriceTestStatus =
                ShortSalePriceTestStatus.getShortSalePriceTestStatus(bytes[1]);
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        final Detail detail = Detail.getDetail(bytes[18]);

        return new ShortSalePriceTestStatusMessage(shortSalePriceTestStatus, timestamp, symbol, detail);
    }

    public ShortSalePriceTestStatus getShortSalePriceTestStatus() {
        return shortSalePriceTestStatus;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    public Detail getDetail() {
        return detail;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final ShortSalePriceTestStatusMessage that = (ShortSalePriceTestStatusMessage) o;
        return timestamp == that.timestamp
                && shortSalePriceTestStatus == that.shortSalePriceTestStatus
                && Objects.equals(symbol, that.symbol)
                && detail == that.detail;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), shortSalePriceTestStatus, timestamp, symbol, detail);
    }

    @Override
    public String toString() {
        return "ShortSalePriceTestStatusMessage{" + "shortSalePriceTestStatus="
                + shortSalePriceTestStatus + ", timestamp="
                + timestamp + ", symbol='"
                + symbol + '\'' + ", detail="
                + detail + "} "
                + super.toString();
    }
}
