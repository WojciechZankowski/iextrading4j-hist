package pl.zankowski.iextrading4j.hist.api.field;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

import static java.lang.Long.compare;

public class Price implements Comparable<Price>, Serializable {

    private static final int SCALE = 4;

    private final long number;

    public Price(final long number) {
        this.number = number;
    }

    public long getNumber() {
        return number;
    }

    public BigDecimal toBigDecimal() {
        return BigDecimal.valueOf(number)
                .scaleByPowerOfTen(-SCALE);
    }

    @Override
    public int compareTo(final Price iexPrice) {
        return compare(this.getNumber(), iexPrice.getNumber());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Price iexPrice = (Price) o;
        return number == iexPrice.number;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(number);
    }

    @Override
    public String toString() {
        return toBigDecimal()
                .toString();
    }
}
