package pl.zankowski.iextrading4j.hist.equities.tops.message.builder;

import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;
import pl.zankowski.iextrading4j.hist.equities.tops.TopsMessageType;
import pl.zankowski.iextrading4j.hist.equities.tops.trading.QuoteUpdateMessage;

public class QuoteUpdateMessageDataBuilder {

    private MessageTypeCode messageType = TopsMessageType.QUOTE_UPDATE;
    private byte messageFlag = 0;
    private long timestamp = 123456789L;
    private String symbol = "AAPL";
    private int bidSize = 100;
    private Price bidPrice = new Price(1234565L);
    private Price askPrice = new Price(1234567L);
    private int askSize = 200;

    public static QuoteUpdateMessage defaultQuoteMessage() {
        return quoteMessage().build();
    }

    public static QuoteUpdateMessageDataBuilder quoteMessage() {
        return new QuoteUpdateMessageDataBuilder();
    }

    public QuoteUpdateMessageDataBuilder withFlag(final byte flag) {
        this.messageFlag = flag;
        return this;
    }

    public QuoteUpdateMessageDataBuilder withMessageType(final MessageTypeCode messageType) {
        this.messageType = messageType;
        return this;
    }

    public QuoteUpdateMessageDataBuilder withMessageFlag(final byte messageFlag) {
        this.messageFlag = messageFlag;
        return this;
    }

    public QuoteUpdateMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public QuoteUpdateMessageDataBuilder withSymbol(final String symbol) {
        this.symbol = symbol;
        return this;
    }

    public QuoteUpdateMessageDataBuilder withBidSize(final int bidSize) {
        this.bidSize = bidSize;
        return this;
    }

    public QuoteUpdateMessageDataBuilder withBidPrice(final Price bidPrice) {
        this.bidPrice = bidPrice;
        return this;
    }

    public QuoteUpdateMessageDataBuilder withAskPrice(final Price askPrice) {
        this.askPrice = askPrice;
        return this;
    }

    public QuoteUpdateMessageDataBuilder withAskSize(final int askSize) {
        this.askSize = askSize;
        return this;
    }

    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                QuoteUpdateMessage.LENGTH,
                messageType.getCode(),
                messageFlag,
                timestamp,
                symbol,
                bidSize,
                bidPrice.getNumber(),
                askPrice.getNumber(),
                askSize);
    }

    public QuoteUpdateMessage build() {
        return QuoteUpdateMessage.createIEXMessage(getBytes());
    }
}
