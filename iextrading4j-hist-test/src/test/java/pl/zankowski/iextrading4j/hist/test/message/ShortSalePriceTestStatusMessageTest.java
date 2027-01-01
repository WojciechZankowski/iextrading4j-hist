package pl.zankowski.iextrading4j.hist.test.message;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.ShortSalePriceTestStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.Detail;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.ShortSalePriceTestStatus;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.administrative.ShortSalePriceTestStatusMessage.createIEXMessage;

class ShortSalePriceTestStatusMessageTest extends ExtendedUnitTestBase {

    @Test
    void testIEXShortSalePriceTestStatusMessage() throws IOException {
        final byte[] packet = loadPacket("ShortSalePriceTestStatusMessage.dump");

        final ShortSalePriceTestStatusMessage message = createIEXMessage(packet);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.SHORT_SALE_PRICE_TEST_STATUS);
        assertThat(message.getShortSalePriceTestStatus()).isEqualTo(ShortSalePriceTestStatus.PRICE_TEST_IN_EFFECT);
        assertThat(message.getTimestamp()).isEqualTo(1509797834359025726L);
        assertThat(message.getSymbol()).isEqualTo("ACET");
        assertThat(message.getDetail()).isEqualTo(Detail.DETAIL_NOT_AVAILABLE);
    }

}
