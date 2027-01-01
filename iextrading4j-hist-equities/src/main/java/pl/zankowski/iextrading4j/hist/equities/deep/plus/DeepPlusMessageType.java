package pl.zankowski.iextrading4j.hist.equities.deep.plus;

import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum DeepPlusMessageType implements MessageTypeCode {

    ADD_ORDER((byte) 0x61),
    ORDER_MODIFY((byte) 0x4d),
    ORDER_DELETE((byte) 0x52),
    ORDER_EXECUTED((byte) 0x4c),
    CLEAR_BOOK((byte) 0x43);

    private static final Map<Byte, DeepPlusMessageType> LOOKUP = new HashMap<>();

    static {
        for (final DeepPlusMessageType value : EnumSet.allOf(DeepPlusMessageType.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    DeepPlusMessageType(final byte code) {
        this.code = code;
    }

    public static DeepPlusMessageType getMessageType(final byte code) {
        return ByteEnumLookupUtil.lookup(DeepPlusMessageType.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }
}
