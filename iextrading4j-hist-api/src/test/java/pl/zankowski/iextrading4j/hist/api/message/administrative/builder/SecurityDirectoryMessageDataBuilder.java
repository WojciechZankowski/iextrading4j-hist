package pl.zankowski.iextrading4j.hist.api.message.administrative.builder;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.administrative.SecurityDirectoryMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.LULDTier;
import pl.zankowski.iextrading4j.hist.api.message.builder.TestDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

public class SecurityDirectoryMessageDataBuilder implements TestDataBuilder {

    private byte flag = (byte) -112;
    private long timestamp = 1494855059287436131L;
    private String symbol = "SNAP";
    private int roundLotSize = 10;
    private Price adjustedPOCPrice = new Price(1234L);
    private LULDTier luldTier = LULDTier.TIER_1_NMS;

    public static SecurityDirectoryMessage defaultDirectoryMessage() {
        return directoryMessage().build();
    }

    public static SecurityDirectoryMessageDataBuilder directoryMessage() {
        return new SecurityDirectoryMessageDataBuilder();
    }

    public SecurityDirectoryMessageDataBuilder withFlag(final byte flag) {
        this.flag = flag;
        return this;
    }

    public SecurityDirectoryMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public SecurityDirectoryMessageDataBuilder withSymbol(final String symbol) {
        this.symbol = symbol;
        return this;
    }

    public SecurityDirectoryMessageDataBuilder withRoundLotSize(final int roundLotSize) {
        this.roundLotSize = roundLotSize;
        return this;
    }

    public SecurityDirectoryMessageDataBuilder withAdjustedPOCPrice(final Price adjustedPOCPrice) {
        this.adjustedPOCPrice = adjustedPOCPrice;
        return this;
    }

    public SecurityDirectoryMessageDataBuilder withLuldTier(final LULDTier luldTier) {
        this.luldTier = luldTier;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                SecurityDirectoryMessage.LENGTH,
                CommonMessageType.SECURITY_DIRECTORY,
                flag,
                timestamp,
                symbol,
                roundLotSize,
                adjustedPOCPrice,
                luldTier);
    }

    public SecurityDirectoryMessage build() {
        return SecurityDirectoryMessage.createIEXMessage(getBytes());
    }
}
