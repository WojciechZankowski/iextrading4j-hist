package pl.zankowski.iextrading4j.hist.api.message.trading.field;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PriceTypeTest {

    @Test
    void shouldSuccessfullyFindEnumBasedOnCode() {
        final PriceType value = PriceType._OFFICIAL_CLOSING_PRICE;

        final PriceType result = PriceType.getPriceType(value.getCode());

        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowAnExceptionForUnknownCode() {
        assertThrows(IllegalArgumentException.class, () -> PriceType.getPriceType((byte) 0x11));
    }

}
