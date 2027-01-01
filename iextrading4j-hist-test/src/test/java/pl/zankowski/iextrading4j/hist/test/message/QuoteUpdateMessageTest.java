package pl.zankowski.iextrading4j.hist.test.message;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.equities.tops.TopsMessageType;
import pl.zankowski.iextrading4j.hist.equities.tops.trading.QuoteUpdateMessage;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.equities.tops.trading.QuoteUpdateMessage.createIEXMessage;

class QuoteUpdateMessageTest extends ExtendedUnitTestBase {

    @Test
    void testIEXQuoteUpdateMessage() throws IOException {
        final byte[] packet = loadPacket("QuoteUpdateMessage.dump");

        final QuoteUpdateMessage message = createIEXMessage(packet);

        assertThat(message.getMessageType()).isEqualTo(TopsMessageType.QUOTE_UPDATE);
        assertThat(message.getTimestamp()).isEqualTo(1509795046074879944L);
        assertThat(message.getSymbol()).isEqualTo("A");
        assertThat(message.getBidSize()).isZero();
        assertThat(message.getBidPrice()).isEqualTo(new Price(0));
        assertThat(message.getAskPrice()).isEqualTo(new Price(0));
        assertThat(message.getAskSize()).isZero();
    }

}
