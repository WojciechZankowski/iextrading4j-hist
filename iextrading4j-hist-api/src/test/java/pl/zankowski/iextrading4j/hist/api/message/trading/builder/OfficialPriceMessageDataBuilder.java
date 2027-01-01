package pl.zankowski.iextrading4j.hist.api.message.trading.builder;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.builder.TestDataBuilder;
import pl.zankowski.iextrading4j.hist.api.message.trading.OfficialPriceMessage;
import pl.zankowski.iextrading4j.hist.api.message.trading.field.PriceType;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

public class OfficialPriceMessageDataBuilder implements TestDataBuilder {

    private PriceType priceType = PriceType._OFFICIAL_CLOSING_PRICE;
    private long timestamp = 1494855059287436131L;
    private String symbol = "SNAP";
    private Price officialPrice = new Price(1234L);

    public static OfficialPriceMessage defaultOfficialPriceMessage() {
        return officialPriceMessage().build();
    }

    public static OfficialPriceMessageDataBuilder officialPriceMessage() {
        return new OfficialPriceMessageDataBuilder();
    }

    public OfficialPriceMessageDataBuilder withPriceType(final PriceType priceType) {
        this.priceType = priceType;
        return this;
    }

    public OfficialPriceMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public OfficialPriceMessageDataBuilder withSymbol(final String symbol) {
        this.symbol = symbol;
        return this;
    }

    public OfficialPriceMessageDataBuilder withOfficialPrice(final Price officialPrice) {
        this.officialPrice = officialPrice;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                OfficialPriceMessage.LENGTH,
                CommonMessageType.OFFICIAL_PRICE_MESSAGE,
                priceType,
                timestamp,
                symbol,
                officialPrice);
    }

    public OfficialPriceMessage build() {
        return OfficialPriceMessage.createIEXMessage(getBytes());
    }
}
