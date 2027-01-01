package pl.zankowski.iextrading4j.hist.api.field;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class IEXPriceTest {

    @Test
    void shouldSuccessfullyCreateInstanceThroughConstructor() {
        final long number = 12345678L;
        final IEXPrice iexPrice = new IEXPrice(number);

        assertThat(iexPrice.getNumber()).isEqualTo(number);
    }

    @Test
    void shouldProperlyFormatPrice() {
        final long number = 1234567;
        final IEXPrice iexPrice = new IEXPrice(number);

        assertThat(iexPrice).hasToString("123.4567");
    }

    @Test
    void twoObjectsShouldBeEqualWithTheSameNumberInside() {
        final long number = 43215678L;
        final IEXPrice firstPrice = new IEXPrice(number);
        final IEXPrice secondPrice = new IEXPrice(number);

        assertThat(firstPrice).isEqualTo(secondPrice);
        assertThat(firstPrice).hasSameHashCodeAs(secondPrice);
    }

    @Test
    void compareShouldReturnOneForBiggerNumber() {
        final long biggerNumber = 12345678L;
        final long smallerNumber = 1234567L;

        final IEXPrice biggerPrice = new IEXPrice(biggerNumber);
        final IEXPrice smallerPrice = new IEXPrice(smallerNumber);

        assertThat(biggerPrice.compareTo(smallerPrice)).isEqualTo(1);
    }

    @Test
    void compareShouldReturnMinusOneForSmallerNumber() {
        final long biggerNumber = 12345678L;
        final long smallerNumber = 1234567L;

        final IEXPrice smallerPrice = new IEXPrice(smallerNumber);
        final IEXPrice biggerPrice = new IEXPrice(biggerNumber);

        assertThat(smallerPrice.compareTo(biggerPrice)).isEqualTo(-1);
    }

    @Test
    void compareShouldReturnZeroForEqualsNumbers() {
        final long number = 12345L;

        final IEXPrice firstPrice = new IEXPrice(number);
        final IEXPrice secondPrice = new IEXPrice(number);

        assertThat(firstPrice.compareTo(secondPrice)).isZero();
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(IEXPrice.class)
                .usingGetClass()
                .verify();
    }

}
