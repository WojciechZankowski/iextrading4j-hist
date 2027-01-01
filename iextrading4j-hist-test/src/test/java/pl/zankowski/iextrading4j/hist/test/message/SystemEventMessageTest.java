package pl.zankowski.iextrading4j.hist.test.message;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.SystemEventMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.SystemEvent;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.administrative.SystemEventMessage.createIEXMessage;

class SystemEventMessageTest extends ExtendedUnitTestBase {

    @Test
    void testIEXSystemEventMessage() throws IOException {
        final byte[] packet = loadPacket("SystemEventMessage.dump");

        final SystemEventMessage message = createIEXMessage(packet);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.SYSTEM_EVENT);
        assertThat(message.getTimestamp()).isEqualTo(1509796800105932526L);
        assertThat(message.getSystemEvent()).isEqualTo(SystemEvent.SYSTEM_HOURS_START);
    }

}
