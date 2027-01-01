package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LULDTierTest {

    @Test
    void shouldSuccessfullyFindEnumBasedOnCode() {
        final LULDTier value = LULDTier.NOT_APPLICABLE;

        final LULDTier result = LULDTier.getLULDTier(value.getCode());

        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowAnExceptionForUnknownCode() {
        assertThrows(IllegalArgumentException.class, () -> LULDTier.getLULDTier((byte) 0x11));
    }

}
