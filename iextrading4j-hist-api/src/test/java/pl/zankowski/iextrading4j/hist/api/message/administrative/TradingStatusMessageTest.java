package pl.zankowski.iextrading4j.hist.api.message.administrative;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.administrative.builder.TradingStatusMessageDataBuilder.defaultTradingStatusMessage;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.TradingStatus;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

class TradingStatusMessageTest {

    @Test
    void constructor() {
        final TradingStatus tradingStatus = TradingStatus.TRADING_HALTED;
        final long timestamp = 1494855059287436131L;
        final String symbol = "SNAP";
        final String reason = "O";

        final byte[] bytes = ByteTestUtil.prepareBytes(
                TradingStatusMessage.LENGTH,
                CommonMessageType.TRADING_STATUS,
                tradingStatus,
                timestamp,
                symbol,
                ByteTestUtil.convert(reason, 4));
        final TradingStatusMessage message = TradingStatusMessage.createIEXMessage(bytes);

        assertThat(message.getTradingStatus()).isEqualTo(tradingStatus);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
        assertThat(message.getSymbol()).isEqualTo(symbol);
        assertThat(message.getReason()).isEqualTo(reason);
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(TradingStatusMessage.class).usingGetClass().verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultTradingStatusMessage()).verify();
    }
}
