package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum SystemEvent implements ByteEnum {

    MESSAGES_START((byte) 0x4f),
    SYSTEM_HOURS_START((byte) 0x53),
    REGULAR_MARKET_HOURS_START((byte) 0x52),
    REGULAR_MARKET_HOURS_END((byte) 0x4d),
    SYSTEM_HOURS_END((byte) 0x45),
    MESSAGES_END((byte) 0x43);

    private static final Map<Byte, SystemEvent> LOOKUP = new HashMap<>();

    static {
        for (final SystemEvent value : EnumSet.allOf(SystemEvent.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    SystemEvent(final byte code) {
        this.code = code;
    }

    public static SystemEvent getSystemEvent(final byte code) {
        return lookup(SystemEvent.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }

}
