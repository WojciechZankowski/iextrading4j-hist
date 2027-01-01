package pl.zankowski.iextrading4j.hist.api.message.trading.builder;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.builder.TestDataBuilder;
import pl.zankowski.iextrading4j.hist.api.message.trading.TradeMessage;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

public class TradeMessageDataBuilder implements TestDataBuilder {

    private MessageTypeCode messageType = CommonMessageType.TRADE_REPORT;
    private byte saleConditionFlag = (byte) -112;
    private long timestamp = 1494855059287436131L;
    private String symbol = "SNAP";
    private int size = 3;
    private Price price = new Price(1234L);
    private long tradeID = 12345L;

    public static TradeMessage defaultTradeMessage() {
        return tradeMessage().build();
    }

    public static TradeMessageDataBuilder tradeMessage() {
        return new TradeMessageDataBuilder();
    }

    public TradeMessageDataBuilder withFlag(final byte flag) {
        this.saleConditionFlag = flag;
        return this;
    }

    public TradeMessageDataBuilder withMessageType(final MessageTypeCode messageType) {
        this.messageType = messageType;
        return this;
    }

    public TradeMessageDataBuilder withSaleConditionFlag(final byte saleConditionFlag) {
        this.saleConditionFlag = saleConditionFlag;
        return this;
    }

    public TradeMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public TradeMessageDataBuilder withSymbol(final String symbol) {
        this.symbol = symbol;
        return this;
    }

    public TradeMessageDataBuilder withSize(final int size) {
        this.size = size;
        return this;
    }

    public TradeMessageDataBuilder withPrice(final Price price) {
        this.price = price;
        return this;
    }

    public TradeMessageDataBuilder withTradeID(final long tradeID) {
        this.tradeID = tradeID;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                TradeMessage.TOPS16_LENGTH, messageType, saleConditionFlag, timestamp, symbol, size, price, tradeID);
    }

    public TradeMessage build() {
        return TradeMessage.createIEXMessage(messageType, getBytes());
    }
}
