package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TradingStatusTest {

    @Test
    void shouldSuccessfullyFindEnumBasedOnCode() {
        final TradingStatus value = TradingStatus.ORDER_ACCEPTANCE_PERIOD_ON_IEX;

        final TradingStatus result = TradingStatus.getTradingStatus(value.getCode());

        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowAnExceptionForUnknownCode() {
        assertThrows(IllegalArgumentException.class, () -> TradingStatus.getTradingStatus((byte) 0x11));
    }

}
