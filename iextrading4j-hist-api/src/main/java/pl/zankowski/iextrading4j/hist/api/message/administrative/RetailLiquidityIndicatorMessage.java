package pl.zankowski.iextrading4j.hist.api.message.administrative;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.RetailLiquidityIndicator;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

import java.util.Arrays;
import java.util.Objects;
import java.util.StringJoiner;

public class RetailLiquidityIndicatorMessage extends AbstractMessage implements TopsMessage, DeepMessage, DeepPlusMessage {

    public static final int LENGTH = 18;

    private final RetailLiquidityIndicator retailLiquidityIndicator;
    private final long timestamp;
    private final String symbol;

    public RetailLiquidityIndicatorMessage(
            final RetailLiquidityIndicator retailLiquidityIndicator,
            final long timestamp,
            final String symbol) {
        super(CommonMessageType.RETAIL_LIQUIDITY_INDICATOR);
        this.retailLiquidityIndicator = retailLiquidityIndicator;
        this.timestamp = timestamp;
        this.symbol = symbol;
    }

    public static RetailLiquidityIndicatorMessage createIEXMessage(final byte[] bytes) {
        final RetailLiquidityIndicator operationalHaltStatus =
                RetailLiquidityIndicator.getRetailLiquidityIndicator(bytes[1]);
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));

        return new RetailLiquidityIndicatorMessage(operationalHaltStatus, timestamp, symbol);
    }

    public RetailLiquidityIndicator getRetailLiquidityIndicator() {
        return retailLiquidityIndicator;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final RetailLiquidityIndicatorMessage that = (RetailLiquidityIndicatorMessage) o;
        return timestamp == that.timestamp
                && retailLiquidityIndicator == that.retailLiquidityIndicator
                && Objects.equals(symbol, that.symbol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), retailLiquidityIndicator, timestamp, symbol);
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", RetailLiquidityIndicatorMessage.class.getSimpleName() + "[", "]")
                .add("retailLiquidityIndicator=" + retailLiquidityIndicator)
                .add("timestamp=" + timestamp)
                .add("symbol='" + symbol + "'")
                .toString();
    }
}
