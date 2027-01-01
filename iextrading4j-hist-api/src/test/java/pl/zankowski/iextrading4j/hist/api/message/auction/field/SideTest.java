package pl.zankowski.iextrading4j.hist.api.message.auction.field;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SideTest {

    @Test
    void shouldSuccessfullyFindEnumBasedOnCode() {
        final Side value = Side.SELL_IMBALANCE;

        final Side result = Side.getSide(value.getCode());

        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowAnExceptionForUnknownCode() {
        assertThrows(IllegalArgumentException.class, () -> Side.getSide((byte) 0x11));
    }

}
