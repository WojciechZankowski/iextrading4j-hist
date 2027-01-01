package pl.zankowski.iextrading4j.hist.api.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pl.zankowski.iextrading4j.hist.api.field.Price;

class ByteConverterTest {

    @Test
    void shouldSuccessfullyConvertBytesToShort() {
        final short value = 24;
        byte[] bytes = ByteTestUtil.convert(value);

        assertThat(ByteConverter.convertBytesToShort(bytes)).isEqualTo(value);
    }

    @Test
    void shouldSuccessfullyConvertBytesToUnsignedShort() {
        final int value = 32817;
        byte[] bytes = ByteTestUtil.convertUnsignedShort(value);

        assertThat(ByteConverter.convertBytesToUnsignedShort(bytes)).isEqualTo(value);
    }

    @Test
    void shouldSuccessfullyConvertBytesToInt() {
        final int value = 123456;
        byte[] bytes = ByteTestUtil.convert(value);

        assertThat(ByteConverter.convertBytesToInt(bytes)).isEqualTo(value);
    }

    @Test
    void shouldSuccessfullyConvertIntegerToBytes() {
        final byte[] bytes = ByteConverter.toByteArray(4);
        byte[] bytes2 = ByteTestUtil.convert(4);
        assertThat(bytes).containsExactly(bytes2);
    }

    @Test
    void shouldSuccessfullyConvertBytesToLong() {
        final long value = 1234567891L;
        byte[] bytes = ByteTestUtil.convert(value);

        assertThat(ByteConverter.convertBytesToLong(bytes)).isEqualTo(value);
    }

    @Test
    void shouldSuccessfullyConvertBytesToIEXPrice() {
        final Price iexPrice = new Price(123456789L);
        byte[] bytes = ByteTestUtil.convert(iexPrice.getNumber());

        assertThat(ByteConverter.convertBytesToIEXPrice(bytes)).isEqualTo(iexPrice);
    }

    @Test
    void shouldSuccessfullyConvertBytesToString() {
        final String symbol = "AAPL";
        byte[] bytes = ByteTestUtil.convert(symbol);

        assertThat(ByteConverter.convertBytesToString(bytes)).isEqualTo(symbol);
    }

    @ValueSource(strings = {"user:password", "useruseruseruseruser:passwordpassword123"})
    @ParameterizedTest
    void shouldSuccessfullyConvertRightPaddedValues(final String value) {
        final byte[] bytes = ByteConverter.convertToRightPaddedString(value, 40);

        assertThat(bytes).hasSize(40).startsWith(value.getBytes());
    }

    @Test
    void shouldThrowAnExceptionIsValueIsExceedingArraySize() {
        assertThrows(
                ArrayIndexOutOfBoundsException.class,
                () -> ByteConverter.convertToRightPaddedString("useruseruseruseruser:passwordpassword1234", 40));
    }
}
