package pl.zankowski.iextrading4j.hist.api.message.administrative.builder;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.RetailLiquidityIndicatorMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.RetailLiquidityIndicator;
import pl.zankowski.iextrading4j.hist.api.message.builder.TestDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

public class RetailLiquidityIndicatorMessageDataBuilder implements TestDataBuilder {

    private RetailLiquidityIndicator retailLiquidityIndicator = RetailLiquidityIndicator.BUY_INTEREST;
    private long timestamp = 1494855059287436131L;
    private String symbol = "SNAP";

    public static RetailLiquidityIndicatorMessage defaultRetailLiquidityIndicator() {
        return retailLiquidityIndicator().build();
    }

    public static RetailLiquidityIndicatorMessageDataBuilder retailLiquidityIndicator() {
        return new RetailLiquidityIndicatorMessageDataBuilder();
    }

    public RetailLiquidityIndicatorMessageDataBuilder withRetailLiquidityIndicator(
            final RetailLiquidityIndicator retailLiquidityIndicator) {
        this.retailLiquidityIndicator = retailLiquidityIndicator;
        return this;
    }

    public RetailLiquidityIndicatorMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public RetailLiquidityIndicatorMessageDataBuilder withSymbol(final String symbol) {
        this.symbol = symbol;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                RetailLiquidityIndicatorMessage.LENGTH,
                CommonMessageType.RETAIL_LIQUIDITY_INDICATOR,
                retailLiquidityIndicator,
                timestamp,
                symbol);
    }

    public RetailLiquidityIndicatorMessage build() {
        return RetailLiquidityIndicatorMessage.createIEXMessage(getBytes());
    }
}
