package pl.zankowski.iextrading4j.hist.api.message.administrative.builder;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.ShortSalePriceTestStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.Detail;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.ShortSalePriceTestStatus;
import pl.zankowski.iextrading4j.hist.api.message.builder.TestDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

public class ShortSalePriceTestStatusMessageDataBuilder implements TestDataBuilder {

    private ShortSalePriceTestStatus shortSalePriceTestStatus = ShortSalePriceTestStatus.PRICE_TEST_IN_EFFECT;
    private long timestamp = 1494855059287436131L;
    private String symbol = "SNAP";
    private Detail detail = Detail.PRICE_TEST_RESTRICTION_DEACTIVATED;

    public static ShortSalePriceTestStatusMessage defaultShortSaleMessage() {
        return shortSaleMessage().build();
    }

    public static ShortSalePriceTestStatusMessageDataBuilder shortSaleMessage() {
        return new ShortSalePriceTestStatusMessageDataBuilder();
    }

    public ShortSalePriceTestStatusMessageDataBuilder withShortSalePriceTestStatus(
            final ShortSalePriceTestStatus shortSalePriceTestStatus) {
        this.shortSalePriceTestStatus = shortSalePriceTestStatus;
        return this;
    }

    public ShortSalePriceTestStatusMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public ShortSalePriceTestStatusMessageDataBuilder withSymbol(final String symbol) {
        this.symbol = symbol;
        return this;
    }

    public ShortSalePriceTestStatusMessageDataBuilder withDetail(final Detail detail) {
        this.detail = detail;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                ShortSalePriceTestStatusMessage.LENGTH,
                CommonMessageType.SHORT_SALE_PRICE_TEST_STATUS,
                shortSalePriceTestStatus,
                timestamp,
                symbol,
                detail);
    }

    public ShortSalePriceTestStatusMessage build() {
        return ShortSalePriceTestStatusMessage.createIEXMessage(getBytes());
    }
}
