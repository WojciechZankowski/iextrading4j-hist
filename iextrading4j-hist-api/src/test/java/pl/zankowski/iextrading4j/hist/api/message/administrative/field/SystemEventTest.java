package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SystemEventTest {

    @Test
    void shouldSuccessfullyFindEnumBasedOnCode() {
        final SystemEvent value = SystemEvent.REGULAR_MARKET_HOURS_END;

        final SystemEvent result = SystemEvent.getSystemEvent(value.getCode());

        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowAnExceptionForUnknownCode() {
        assertThrows(IllegalArgumentException.class, () -> SystemEvent.getSystemEvent((byte) 0x11));
    }

}
