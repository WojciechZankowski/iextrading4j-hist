package pl.zankowski.iextrading4j.hist.equities.deep.trading.builder;

import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.builder.TestDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;
import pl.zankowski.iextrading4j.hist.equities.deep.DeepMessageType;
import pl.zankowski.iextrading4j.hist.equities.deep.trading.PriceLevelUpdateMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.trading.field.EventFlag;

public class PriceLevelUpdateMessageDataBuilder implements TestDataBuilder {

    private MessageTypeCode messageType = DeepMessageType.PRICE_LEVEL_UPDATE_BUY;
    private EventFlag eventFlag = EventFlag.EVENT_PROCESSING_COMPLETE;
    private long timestamp = 1494855059287436131L;
    private String symbol = "SNAP";
    private int size = 12;
    private Price price = new Price(1234L);

    public static PriceLevelUpdateMessage defaultPriceLevelMessage() {
        return priceLevelMessage().build();
    }

    public static PriceLevelUpdateMessageDataBuilder priceLevelMessage() {
        return new PriceLevelUpdateMessageDataBuilder();
    }

    public PriceLevelUpdateMessageDataBuilder withMessageType(final MessageTypeCode messageType) {
        this.messageType = messageType;
        return this;
    }

    public PriceLevelUpdateMessageDataBuilder withEventFlag(final EventFlag eventFlag) {
        this.eventFlag = eventFlag;
        return this;
    }

    public PriceLevelUpdateMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public PriceLevelUpdateMessageDataBuilder withSymbol(final String symbol) {
        this.symbol = symbol;
        return this;
    }

    public PriceLevelUpdateMessageDataBuilder withSize(final int size) {
        this.size = size;
        return this;
    }

    public PriceLevelUpdateMessageDataBuilder withPrice(final Price price) {
        this.price = price;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                PriceLevelUpdateMessage.LENGTH, messageType, eventFlag, timestamp, symbol, size, price);
    }

    public PriceLevelUpdateMessage build() {
        return PriceLevelUpdateMessage.createIEXMessage(messageType, getBytes());
    }
}
