package pl.zankowski.iextrading4j.hist.api.field;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PriceTest {

    @Test
    void shouldSuccessfullyCreateInstanceThroughConstructor() {
        final long number = 12345678L;
        final Price iexPrice = new Price(number);

        assertThat(iexPrice.getNumber()).isEqualTo(number);
    }

    @Test
    void shouldProperlyFormatPrice() {
        final long number = 1234567;
        final Price iexPrice = new Price(number);

        assertThat(iexPrice).hasToString("123.4567");
    }

    @Test
    void twoObjectsShouldBeEqualWithTheSameNumberInside() {
        final long number = 43215678L;
        final Price firstPrice = new Price(number);
        final Price secondPrice = new Price(number);

        assertThat(firstPrice).isEqualTo(secondPrice);
        assertThat(firstPrice).hasSameHashCodeAs(secondPrice);
    }

    @Test
    void compareShouldReturnOneForBiggerNumber() {
        final long biggerNumber = 12345678L;
        final long smallerNumber = 1234567L;

        final Price biggerPrice = new Price(biggerNumber);
        final Price smallerPrice = new Price(smallerNumber);

        assertThat(biggerPrice.compareTo(smallerPrice)).isEqualTo(1);
    }

    @Test
    void compareShouldReturnMinusOneForSmallerNumber() {
        final long biggerNumber = 12345678L;
        final long smallerNumber = 1234567L;

        final Price smallerPrice = new Price(smallerNumber);
        final Price biggerPrice = new Price(biggerNumber);

        assertThat(smallerPrice.compareTo(biggerPrice)).isEqualTo(-1);
    }

    @Test
    void compareShouldReturnZeroForEqualsNumbers() {
        final long number = 12345L;

        final Price firstPrice = new Price(number);
        final Price secondPrice = new Price(number);

        assertThat(firstPrice.compareTo(secondPrice)).isZero();
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(Price.class)
                .usingGetClass()
                .verify();
    }

}
