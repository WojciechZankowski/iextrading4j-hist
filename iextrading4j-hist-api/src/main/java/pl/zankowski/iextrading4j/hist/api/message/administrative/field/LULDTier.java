package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum LULDTier implements ByteEnum {

    NOT_APPLICABLE((byte) 0x0),
    TIER_1_NMS((byte) 0x1),
    TIER_2_NMS((byte) 0x2);

    private static final Map<Byte, LULDTier> LOOKUP = new HashMap<>();

    static {
        for (final LULDTier value : EnumSet.allOf(LULDTier.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    LULDTier(final byte code) {
        this.code = code;
    }

    public static LULDTier getLULDTier(final byte code) {
        return lookup(LULDTier.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }
}
