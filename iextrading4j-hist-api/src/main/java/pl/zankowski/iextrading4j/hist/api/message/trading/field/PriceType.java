package pl.zankowski.iextrading4j.hist.api.message.trading.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum PriceType implements ByteEnum {

    _OFFICIAL_OPENING_PRICE((byte) 0x51),
    _OFFICIAL_CLOSING_PRICE((byte) 0x4d);

    private static final Map<Byte, PriceType> LOOKUP = new HashMap<>();

    static {
        for (final PriceType value : EnumSet.allOf(PriceType.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    PriceType(final byte code) {
        this.code = code;
    }

    @Override
    public byte getCode() {
        return code;
    }

    public static PriceType getPriceType(final byte code) {
        return lookup(PriceType.class, LOOKUP, code);
    }

}
