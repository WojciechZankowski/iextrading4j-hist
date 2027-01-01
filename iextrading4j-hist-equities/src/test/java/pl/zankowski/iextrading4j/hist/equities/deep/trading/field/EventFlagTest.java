package pl.zankowski.iextrading4j.hist.equities.deep.trading.field;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class EventFlagTest {

    @Test
    void shouldSuccessfullyFindEnumBasedOnCode() {
        final EventFlag value = EventFlag.ORDER_BOOK_IS_PROCESSING_EVENT;

        final EventFlag result = EventFlag.getEventFlag(value.getCode());

        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowAnExceptionForUnknownCode() {
        assertThrows(IllegalArgumentException.class, () -> EventFlag.getEventFlag((byte) 0x11));
    }
}
