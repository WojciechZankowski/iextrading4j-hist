package pl.zankowski.iextrading4j.hist.equities.deep.plus.trading.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;
import pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum DeepPlusSide implements ByteEnum {

    BUY((byte) 0x38),
    SELL((byte) 0x35);

    private static final Map<Byte, DeepPlusSide> LOOKUP = new HashMap<>();

    static {
        for (final DeepPlusSide value : EnumSet.allOf(DeepPlusSide.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    DeepPlusSide(final byte code) {
        this.code = code;
    }

    public static DeepPlusSide getSide(final byte code) {
        return ByteEnumLookupUtil.lookup(DeepPlusSide.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }
}
