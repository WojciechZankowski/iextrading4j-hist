package pl.zankowski.iextrading4j.hist.equities.deep.administrative.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum SecurityEvent implements ByteEnum {

    OPENING_PROCESS_COMPLETE((byte) 0x4f),
    CLOSING_PROCESS_COMPLETE((byte) 0x43);

    private static final Map<Byte, SecurityEvent> LOOKUP = new HashMap<>();

    static {
        for (final SecurityEvent value : EnumSet.allOf(SecurityEvent.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    SecurityEvent(byte code) {
        this.code = code;
    }

    public static SecurityEvent getSecurityEvent(final byte code) {
        return lookup(SecurityEvent.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }

}
