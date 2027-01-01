package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OperationalHaltStatusTest {

    @Test
    void shouldSuccessfullyFindEnumBasedOnCode() {
        final OperationalHaltStatus value = OperationalHaltStatus.NOT_OPERATIONAL_HALTED;

        final OperationalHaltStatus result = OperationalHaltStatus.getOperationalHaltStatus(value.getCode());

        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowAnExceptionForUnknownCode() {
        assertThrows(IllegalArgumentException.class,
                () -> OperationalHaltStatus.getOperationalHaltStatus((byte) 0x11));
    }

}
