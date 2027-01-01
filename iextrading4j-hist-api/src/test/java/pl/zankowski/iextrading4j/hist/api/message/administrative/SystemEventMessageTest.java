package pl.zankowski.iextrading4j.hist.api.message.administrative;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.SystemEvent;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.administrative.builder.SystemEventMessageDataBuilder.defaultSystemEventMessage;

class SystemEventMessageTest {

    @Test
    void constructor() {
        final SystemEvent systemEvent = SystemEvent.MESSAGES_START;
        final long timestamp = 1494855059287436131L;

        final byte[] bytes = ByteTestUtil.prepareBytes(SystemEventMessage.LENGTH, CommonMessageType.SYSTEM_EVENT,
                systemEvent, timestamp);
        final SystemEventMessage message = SystemEventMessage.createIEXMessage(bytes);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.SYSTEM_EVENT);
        assertThat(message.getSystemEvent()).isEqualTo(systemEvent);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(SystemEventMessage.class)
                .usingGetClass()
                .verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultSystemEventMessage())
                .verify();
    }

}
