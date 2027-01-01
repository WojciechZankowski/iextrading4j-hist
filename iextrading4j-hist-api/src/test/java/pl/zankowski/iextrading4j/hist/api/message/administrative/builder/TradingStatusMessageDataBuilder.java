package pl.zankowski.iextrading4j.hist.api.message.administrative.builder;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.TradingStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.TradingStatus;
import pl.zankowski.iextrading4j.hist.api.message.builder.TestDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

public class TradingStatusMessageDataBuilder implements TestDataBuilder {

    private TradingStatus tradingStatus = TradingStatus.TRADING_HALTED;
    private long timestamp = 1494855059287436131L;
    private String symbol = "SNAP";
    private String reason = "O";

    public static TradingStatusMessage defaultTradingStatusMessage() {
        return tradingStatusMessage().build();
    }

    public static TradingStatusMessageDataBuilder tradingStatusMessage() {
        return new TradingStatusMessageDataBuilder();
    }

    public TradingStatusMessageDataBuilder withTradingStatus(final TradingStatus tradingStatus) {
        this.tradingStatus = tradingStatus;
        return this;
    }

    public TradingStatusMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public TradingStatusMessageDataBuilder withSymbol(final String symbol) {
        this.symbol = symbol;
        return this;
    }

    public TradingStatusMessageDataBuilder withReason(final String reason) {
        this.reason = reason;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                TradingStatusMessage.LENGTH,
                CommonMessageType.TRADING_STATUS,
                tradingStatus,
                timestamp,
                symbol,
                ByteTestUtil.convert(reason, 4));
    }

    public TradingStatusMessage build() {
        return TradingStatusMessage.createIEXMessage(getBytes());
    }
}
