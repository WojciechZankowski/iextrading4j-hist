package pl.zankowski.iextrading4j.hist.equities.deep.administrative;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;
import pl.zankowski.iextrading4j.hist.equities.deep.administrative.field.SecurityEvent;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.equities.deep.administrative.builder.SecurityEventMessageDataBuilder.defaultSecurityEventMessage;

class SecurityEventMessageTest {

    @Test
    void constructor() {
        final SecurityEvent securityEvent = SecurityEvent.OPENING_PROCESS_COMPLETE;
        final long timestamp = 1494855059287436131L;
        final String symbol = "SNAP";

        final byte[] bytes = ByteTestUtil.prepareBytes(SecurityEventMessage.LENGTH,
                CommonMessageType.SECURITY_EVENT, securityEvent, timestamp, symbol);
        final SecurityEventMessage message = SecurityEventMessage.createIEXMessage(bytes);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.SECURITY_EVENT);
        assertThat(message.getSecurityEvent()).isEqualTo(securityEvent);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
        assertThat(message.getSymbol()).isEqualTo(symbol);
        assertThat(message.getSymbol()).isEqualTo(symbol);
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(SecurityEventMessage.class)
                .usingGetClass()
                .verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultSecurityEventMessage())
                .verify();
    }

}
