package pl.zankowski.iextrading4j.hist.api.message.administrative;

import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.TradingStatus;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

import java.util.Arrays;
import java.util.Objects;

import static pl.zankowski.iextrading4j.hist.api.CommonMessageType.TRADING_STATUS;

public class TradingStatusMessage extends AbstractMessage implements TopsMessage, DeepMessage, DeepPlusMessage {

    public static final int LENGTH = 22;

    private final TradingStatus tradingStatus;
    private final long timestamp;
    private final String symbol;
    private final String reason;

    private TradingStatusMessage(
            final TradingStatus tradingStatus,
            final long timestamp,
            final String symbol,
            final String reason) {
        super(TRADING_STATUS);
        this.tradingStatus = tradingStatus;
        this.timestamp = timestamp;
        this.symbol = symbol;
        this.reason = reason;
    }

    public static TradingStatusMessage createIEXMessage(final byte[] bytes) {
        final TradingStatus tradingStatus = TradingStatus.getTradingStatus(bytes[1]);
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        final String reason = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 18, 22));

        return new TradingStatusMessage(tradingStatus, timestamp, symbol, reason);
    }

    public TradingStatus getTradingStatus() {
        return tradingStatus;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getReason() {
        return reason;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final TradingStatusMessage that = (TradingStatusMessage) o;
        return timestamp == that.timestamp &&
                tradingStatus == that.tradingStatus &&
                Objects.equals(symbol, that.symbol) &&
                Objects.equals(reason, that.reason);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tradingStatus, timestamp, symbol, reason);
    }

    @Override
    public String toString() {
        return "TradingStatusMessage{" +
                "tradingStatus=" + tradingStatus +
                ", timestamp=" + timestamp +
                ", symbol='" + symbol + '\'' +
                ", reason='" + reason + '\'' +
                "} " + super.toString();
    }
}
