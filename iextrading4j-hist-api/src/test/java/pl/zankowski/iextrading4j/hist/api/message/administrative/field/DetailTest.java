package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DetailTest {

    @Test
    void shouldSuccessfullyFindEnumBasedOnCode() {
        final Detail value = Detail.NO_PRICE_TEST;

        final Detail result = Detail.getDetail(value.getCode());

        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowAnExceptionForUnknownCode() {
        assertThrows(IllegalArgumentException.class, () -> Detail.getDetail((byte) 0x11));
    }

}
