package pl.zankowski.iextrading4j.hist.api.message.administrative;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.administrative.builder.RetailLiquidityIndicatorMessageDataBuilder.defaultRetailLiquidityIndicator;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.RetailLiquidityIndicator;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

class RetailLiquidityIndicatorMessageTest {

    @Test
    void constructor() {
        final RetailLiquidityIndicator retailLiquidityIndicator = RetailLiquidityIndicator.BUY_AND_SELL_INTEREST;
        final long timestamp = 1494855059287436131L;
        final String symbol = "SNAP";

        final byte[] bytes = ByteTestUtil.prepareBytes(
                RetailLiquidityIndicatorMessage.LENGTH,
                CommonMessageType.RETAIL_LIQUIDITY_INDICATOR,
                retailLiquidityIndicator,
                timestamp,
                symbol);
        final RetailLiquidityIndicatorMessage message = RetailLiquidityIndicatorMessage.createIEXMessage(bytes);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.RETAIL_LIQUIDITY_INDICATOR);
        assertThat(message.getRetailLiquidityIndicator()).isEqualTo(retailLiquidityIndicator);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
        assertThat(message.getSymbol()).isEqualTo(symbol);
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(RetailLiquidityIndicatorMessage.class)
                .usingGetClass()
                .verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultRetailLiquidityIndicator()).verify();
    }
}
