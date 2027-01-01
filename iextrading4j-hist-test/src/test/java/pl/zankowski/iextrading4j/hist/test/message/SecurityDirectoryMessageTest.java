package pl.zankowski.iextrading4j.hist.test.message;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.administrative.SecurityDirectoryMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.LULDTier;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.administrative.SecurityDirectoryMessage.createIEXMessage;

class SecurityDirectoryMessageTest extends ExtendedUnitTestBase {

    @Test
    void testIEXSecurityDirectoryMessage() throws IOException {
        final byte[] packet = loadPacket("SecurityDirectoryMessage.dump");

        final SecurityDirectoryMessage message = createIEXMessage(packet);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.SECURITY_DIRECTORY);
        assertThat(message.getTimestamp()).isEqualTo(1509795046090464161L);
        assertThat(message.getSymbol()).isEqualTo("ZEXIT");
        assertThat(message.getRoundLotSize()).isEqualTo(100);
        assertThat(message.getAdjustedPOCPrice()).isEqualTo(new Price(100000));
        assertThat(message.getLuldTier()).isEqualTo(LULDTier.TIER_1_NMS);
    }

}
