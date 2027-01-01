package pl.zankowski.iextrading4j.hist.api.message.trading;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.trading.builder.TradeMessageDataBuilder.defaultTradeMessage;

class TradeMessageTest {

    @Test
    void constructor() {
        final MessageTypeCode messageType = CommonMessageType.TRADE_REPORT;
        final byte saleConditionFlag = -64;
        final long timestamp = 1494855059287436131L;
        final String symbol = "SNAP";
        final int size = 3;
        final Price price = new Price(1234L);
        final long tradeID = 12345L;

        final byte[] bytes = ByteTestUtil.prepareBytes(TradeMessage.TOPS16_LENGTH, messageType, saleConditionFlag,
                timestamp, symbol, size, price, tradeID);
        final TradeMessage message = TradeMessage.createIEXMessage(messageType, bytes);

        assertThat(message.getMessageType()).isEqualTo(messageType);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
        assertThat(message.getSymbol()).isEqualTo(symbol);
        assertThat(message.getSize()).isEqualTo(size);
        assertThat(message.getPrice()).isEqualTo(price);
        assertThat(message.getTradeID()).isEqualTo(tradeID);
        assertThat(message.getSaleConditionFlag()).isEqualTo(saleConditionFlag);
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(TradeMessage.class)
                .usingGetClass()
                .verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultTradeMessage())
                .verify();
    }

}
