package pl.zankowski.iextrading4j.hist.equities.deep.administrative.field;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SecurityEventTest {

    @Test
    void shouldSuccessfullyFindEnumBasedOnCode() {
        final SecurityEvent value = SecurityEvent.CLOSING_PROCESS_COMPLETE;

        final SecurityEvent result = SecurityEvent.getSecurityEvent(value.getCode());

        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowAnExceptionForUnknownCode() {
        assertThrows(IllegalArgumentException.class, () -> SecurityEvent.getSecurityEvent((byte) 0x11));
    }
}
