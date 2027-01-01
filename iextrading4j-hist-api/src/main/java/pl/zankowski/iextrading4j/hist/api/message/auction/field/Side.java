package pl.zankowski.iextrading4j.hist.api.message.auction.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum Side implements ByteEnum {

    BUY_IMBALANCE((byte) 0x42),
    SELL_IMBALANCE((byte) 0x53),
    NO_IMBALANCE((byte) 0x4e);

    private static final Map<Byte, Side> LOOKUP = new HashMap<>();

    static {
        for (final Side value : EnumSet.allOf(Side.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    Side(final byte code) {
        this.code = code;
    }

    public static Side getSide(final byte code) {
        return lookup(Side.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }
}
