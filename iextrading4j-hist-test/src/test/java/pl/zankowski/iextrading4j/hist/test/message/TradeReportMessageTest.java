package pl.zankowski.iextrading4j.hist.test.message;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.trading.TradeMessage;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.trading.TradeMessage.createIEXMessage;

class TradeReportMessageTest extends ExtendedUnitTestBase {

    @Test
    void testIEXTradeReportMessage() throws IOException {
        final byte[] packet = loadPacket("TradeReportMessage.dump");

        final TradeMessage message = createIEXMessage(CommonMessageType.TRADE_REPORT, packet);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.TRADE_REPORT);
        assertThat(message.getTimestamp()).isEqualTo(1509799811101738406L);
        assertThat(message.getSymbol()).isEqualTo("ZXIET");
        assertThat(message.getSize()).isEqualTo(471);
        assertThat(message.getPrice()).isEqualTo(new Price(999500));
        assertThat(message.getTradeID()).isEqualTo(3914566);
    }

}
