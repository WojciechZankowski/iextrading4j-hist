package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum ShortSalePriceTestStatus implements ByteEnum {

    PRICE_TEST_NOT_IN_EFFECT((byte) 0x0),
    PRICE_TEST_IN_EFFECT((byte) 0x1);

    private static final Map<Byte, ShortSalePriceTestStatus> LOOKUP = new HashMap<>();

    static {
        for (final ShortSalePriceTestStatus value : EnumSet.allOf(ShortSalePriceTestStatus.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    ShortSalePriceTestStatus(final byte code) {
        this.code = code;
    }

    public static ShortSalePriceTestStatus getShortSalePriceTestStatus(final byte code) {
        return lookup(ShortSalePriceTestStatus.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }
}
