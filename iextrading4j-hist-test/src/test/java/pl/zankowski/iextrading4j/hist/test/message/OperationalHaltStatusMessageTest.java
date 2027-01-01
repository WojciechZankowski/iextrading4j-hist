package pl.zankowski.iextrading4j.hist.test.message;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.OperationalHaltStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.OperationalHaltStatus;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.administrative.OperationalHaltStatusMessage.createIEXMessage;

class OperationalHaltStatusMessageTest extends ExtendedUnitTestBase {

    @Test
    void testIEXOperationalHaltStatusMessage() throws IOException {
        final byte[] packet = loadPacket("OperationalHaltStatusMessage.dump");

        final OperationalHaltStatusMessage message = createIEXMessage(packet);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.OPERATIONAL_HALT_STATUS);
        assertThat(message.getOperationalHaltStatus()).isEqualTo(OperationalHaltStatus.NOT_OPERATIONAL_HALTED);
        assertThat(message.getTimestamp()).isEqualTo(1509795046074896417L);
        assertThat(message.getSymbol()).isEqualTo("AA");
    }

}
