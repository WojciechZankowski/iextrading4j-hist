package pl.zankowski.iextrading4j.hist.api.message.administrative;

import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.LULDTier;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

import java.util.Arrays;
import java.util.Objects;

import static pl.zankowski.iextrading4j.hist.api.CommonMessageType.SECURITY_DIRECTORY;

public class SecurityDirectoryMessage extends AbstractMessage implements TopsMessage, DeepMessage, DeepPlusMessage {

    public static final int LENGTH = 31;

    private final byte flag;
    private final long timestamp;
    private final String symbol;
    private final int roundLotSize;
    private final Price adjustedPOCPrice;
    private final LULDTier luldTier;

    private SecurityDirectoryMessage(
            final byte flag,
            final long timestamp,
            final String symbol,
            final int roundLotSize,
            final Price adjustedPOCPrice,
            final LULDTier luldTier) {
        super(SECURITY_DIRECTORY);
        this.flag = flag;
        this.timestamp = timestamp;
        this.symbol = symbol;
        this.roundLotSize = roundLotSize;
        this.adjustedPOCPrice = adjustedPOCPrice;
        this.luldTier = luldTier;
    }

    public boolean isTestSecurity() {
        return (flag & 0x80) != 0;
    }

    public boolean isWhenIssuedSecurity() {
        return (flag & 0x40) != 0;
    }

    public boolean isETP() {
        return (flag & 0x20) != 0;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getRoundLotSize() {
        return roundLotSize;
    }

    public Price getAdjustedPOCPrice() {
        return adjustedPOCPrice;
    }

    public LULDTier getLuldTier() {
        return luldTier;
    }

    public static SecurityDirectoryMessage createIEXMessage(final byte[] bytes) {
        final byte iexSecurityDirectoryFlag = bytes[1];
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        final int roundLotSize = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 18, 22));
        final Price adjustedPOCPrice = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 22, 30));
        final LULDTier iexluldTier = LULDTier.getLULDTier(bytes[30]);

        return new SecurityDirectoryMessage(iexSecurityDirectoryFlag, timestamp, symbol, roundLotSize,
                adjustedPOCPrice, iexluldTier);
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final SecurityDirectoryMessage that = (SecurityDirectoryMessage) o;
        return timestamp == that.timestamp &&
                roundLotSize == that.roundLotSize &&
                flag == that.flag &&
                Objects.equals(symbol, that.symbol) &&
                Objects.equals(adjustedPOCPrice, that.adjustedPOCPrice) &&
                luldTier == that.luldTier;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), flag, timestamp, symbol, roundLotSize, adjustedPOCPrice, luldTier);
    }

    @Override
    public String toString() {
        return "SecurityDirectoryMessage{" +
                "flag=" + flag +
                ", timestamp=" + timestamp +
                ", symbol='" + symbol + '\'' +
                ", roundLotSize=" + roundLotSize +
                ", adjustedPOCPrice=" + adjustedPOCPrice +
                ", luldTier=" + luldTier +
                "} " + super.toString();
    }
}
