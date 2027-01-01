package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum Detail implements ByteEnum {

    NO_PRICE_TEST((byte) 0x20),
    PRICE_TEST_RESTRICTION_IN_EFFECT((byte) 0x41),
    PRICE_TEST_RESTRICTION_REMAINS((byte) 0x43),
    PRICE_TEST_RESTRICTION_DEACTIVATED((byte) 0x44),
    DETAIL_NOT_AVAILABLE((byte) 0x4e);

    private static final Map<Byte, Detail> LOOKUP = new HashMap<>();

    static {
        for (final Detail value : EnumSet.allOf(Detail.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    Detail(final byte code) {
        this.code = code;
    }

    public static Detail getDetail(final byte code) {
        return lookup(Detail.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }
}
