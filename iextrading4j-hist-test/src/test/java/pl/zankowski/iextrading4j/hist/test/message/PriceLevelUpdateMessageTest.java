package pl.zankowski.iextrading4j.hist.test.message;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.equities.deep.DeepMessageType;
import pl.zankowski.iextrading4j.hist.equities.deep.trading.PriceLevelUpdateMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.trading.field.EventFlag;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.equities.deep.trading.PriceLevelUpdateMessage.createIEXMessage;

class PriceLevelUpdateMessageTest extends ExtendedUnitTestBase {

    @Test
    void testIEXPriceLevelUpdateMessage() throws IOException {
        final byte[] packet = loadPacket("PriceLevelUpdateMessage.dump");

        final PriceLevelUpdateMessage message = createIEXMessage(DeepMessageType.PRICE_LEVEL_UPDATE_BUY, packet);

        assertThat(message.getMessageType()).isEqualTo(DeepMessageType.PRICE_LEVEL_UPDATE_BUY);
        assertThat(message.getEventFlag()).isEqualTo(EventFlag.EVENT_PROCESSING_COMPLETE);
        assertThat(message.getTimestamp()).isEqualTo(1509799810232574926L);
        assertThat(message.getSymbol()).isEqualTo("ZXIET");
        assertThat(message.getSize()).isEqualTo(5431);
        assertThat(message.getPrice()).isEqualTo(new Price(999100));
    }

}
