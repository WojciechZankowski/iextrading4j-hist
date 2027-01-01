package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ShortSalePriceTestStatusTest {

    @Test
    void shouldSuccessfullyFindEnumBasedOnCode() {
        final ShortSalePriceTestStatus value = ShortSalePriceTestStatus.PRICE_TEST_NOT_IN_EFFECT;

        final ShortSalePriceTestStatus result = ShortSalePriceTestStatus.getShortSalePriceTestStatus(value.getCode());

        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowAnExceptionForUnknownCode() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ShortSalePriceTestStatus.getShortSalePriceTestStatus((byte) 0x11));
    }
}
