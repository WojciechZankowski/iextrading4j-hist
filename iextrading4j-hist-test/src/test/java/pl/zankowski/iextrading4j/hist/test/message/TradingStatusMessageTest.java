package pl.zankowski.iextrading4j.hist.test.message;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.TradingStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.TradingStatus;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.administrative.TradingStatusMessage.createIEXMessage;

class TradingStatusMessageTest extends ExtendedUnitTestBase {

    @Test
    void testIEXTradingStatusMessage() throws IOException {
        final byte[] packet = loadPacket("TradingStatusMessage.dump");

        final TradingStatusMessage message = createIEXMessage(packet);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.TRADING_STATUS);
        assertThat(message.getTradingStatus()).isEqualTo(TradingStatus.TRADING_HALTED);
        assertThat(message.getTimestamp()).isEqualTo(1509797845011734394L);
        assertThat(message.getSymbol()).isEqualTo("ZWZZT");
        assertThat(message.getReason()).isEqualTo("NA");
    }

}
