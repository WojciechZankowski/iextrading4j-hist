package pl.zankowski.iextrading4j.hist.equities.tops.message;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static pl.zankowski.iextrading4j.hist.equities.tops.message.builder.QuoteUpdateMessageDataBuilder.defaultQuoteMessage;
import static pl.zankowski.iextrading4j.hist.equities.tops.message.builder.QuoteUpdateMessageDataBuilder.quoteMessage;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.exception.MessageException;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;
import pl.zankowski.iextrading4j.hist.equities.tops.TopsMessageType;
import pl.zankowski.iextrading4j.hist.equities.tops.trading.QuoteUpdateMessage;

class QuoteUpdateMessageTest {

    @Test
    void shouldSuccessfullyCreateQuoteUpdateInstance() {
        final MessageTypeCode messageType = TopsMessageType.QUOTE_UPDATE;
        final byte messageFlag = (byte) 0x80;
        final long timestamp = 123456789L;
        final String symbol = "AAPL";
        final int bidSize = 100;
        final Price bidPrice = new Price(1234565L);
        final Price askPrice = new Price(1234567L);
        final int askSize = 200;

        final byte[] data = ByteTestUtil.prepareBytes(
                QuoteUpdateMessage.LENGTH,
                messageType.getCode(),
                messageFlag,
                timestamp,
                symbol,
                bidSize,
                bidPrice.getNumber(),
                askPrice.getNumber(),
                askSize);
        final QuoteUpdateMessage iexQuoteUpdateMessage = QuoteUpdateMessage.createIEXMessage(data);

        assertThat(iexQuoteUpdateMessage.getMessageType()).isEqualTo(messageType);
        assertThat(iexQuoteUpdateMessage.isHalted()).isTrue();
        assertThat(iexQuoteUpdateMessage.isPrePostMarketSession()).isFalse();
        assertThat(iexQuoteUpdateMessage.getTimestamp()).isEqualTo(timestamp);
        assertThat(iexQuoteUpdateMessage.getSymbol()).isEqualTo(symbol);
        assertThat(iexQuoteUpdateMessage.getBidSize()).isEqualTo(bidSize);
        assertThat(iexQuoteUpdateMessage.getBidPrice()).isEqualTo(bidPrice);
        assertThat(iexQuoteUpdateMessage.getAskPrice()).isEqualTo(askPrice);
        assertThat(iexQuoteUpdateMessage.getAskSize()).isEqualTo(askSize);
    }

    @Test
    void testIsPrePostMarketSession() {
        final QuoteUpdateMessage iexQuoteUpdateMessage =
                quoteMessage().withFlag((byte) 0x40).build();

        assertThat(iexQuoteUpdateMessage.isHalted()).isFalse();
        assertThat(iexQuoteUpdateMessage.isPrePostMarketSession()).isTrue();
    }

    @Test
    void shouldRejectTruncatedQuoteUpdate() {
        assertThatThrownBy(() -> QuoteUpdateMessage.createIEXMessage(new byte[QuoteUpdateMessage.LENGTH - 1]))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("requires 42 bytes");
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(QuoteUpdateMessage.class).usingGetClass().verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultQuoteMessage()).verify();
    }
}
