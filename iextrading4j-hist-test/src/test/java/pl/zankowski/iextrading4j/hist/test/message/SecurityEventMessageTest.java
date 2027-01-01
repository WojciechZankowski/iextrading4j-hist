package pl.zankowski.iextrading4j.hist.test.message;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.equities.deep.administrative.SecurityEventMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.administrative.field.SecurityEvent;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

class SecurityEventMessageTest extends ExtendedUnitTestBase {

    @Test
    void testSecurityEventMessage() throws IOException {
        final byte[] bytes = loadPacket("SecurityEventMessage.dump");

        final SecurityEventMessage message = SecurityEventMessage.createIEXMessage(bytes);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.SECURITY_EVENT);
        assertThat(message.getSymbol()).isEqualTo("ACRX");
        assertThat(message.getTimestamp()).isEqualTo(1509802200000227375L);
        assertThat(message.getSecurityEvent()).isEqualTo(SecurityEvent.OPENING_PROCESS_COMPLETE);
    }
}
