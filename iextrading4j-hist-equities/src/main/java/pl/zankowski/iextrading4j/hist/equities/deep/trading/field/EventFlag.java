package pl.zankowski.iextrading4j.hist.equities.deep.trading.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum EventFlag implements ByteEnum {

    ORDER_BOOK_IS_PROCESSING_EVENT((byte) 0x0),
    EVENT_PROCESSING_COMPLETE((byte) 0x1);

    private static final Map<Byte, EventFlag> LOOKUP = new HashMap<>();

    static {
        for (final EventFlag value : EnumSet.allOf(EventFlag.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    EventFlag(final byte code) {
        this.code = code;
    }

    @Override
    public byte getCode() {
        return code;
    }

    public static EventFlag getEventFlag(final byte code) {
        return lookup(EventFlag.class, LOOKUP, code);
    }

}
