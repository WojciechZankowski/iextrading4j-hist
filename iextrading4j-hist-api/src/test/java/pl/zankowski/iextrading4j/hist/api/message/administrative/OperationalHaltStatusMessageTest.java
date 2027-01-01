package pl.zankowski.iextrading4j.hist.api.message.administrative;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.administrative.builder.OperationalHaltStatusMessageDataBuilder.defaultHaltStatusMessage;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.OperationalHaltStatus;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

class OperationalHaltStatusMessageTest {

    @Test
    void constructor() {
        final OperationalHaltStatus haltStatus = OperationalHaltStatus.NOT_OPERATIONAL_HALTED;
        final long timestamp = 1494855059287436131L;
        final String symbol = "SNAP";

        final byte[] bytes = ByteTestUtil.prepareBytes(
                OperationalHaltStatusMessage.LENGTH,
                CommonMessageType.OPERATIONAL_HALT_STATUS,
                haltStatus,
                timestamp,
                symbol);
        final OperationalHaltStatusMessage message = OperationalHaltStatusMessage.createIEXMessage(bytes);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.OPERATIONAL_HALT_STATUS);
        assertThat(message.getOperationalHaltStatus()).isEqualTo(haltStatus);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
        assertThat(message.getSymbol()).isEqualTo(symbol);
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(OperationalHaltStatusMessage.class)
                .usingGetClass()
                .verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultHaltStatusMessage()).verify();
    }
}
