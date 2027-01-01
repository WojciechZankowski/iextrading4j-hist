package pl.zankowski.iextrading4j.hist.equities.deep;

import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum DeepMessageType implements MessageTypeCode {

    PRICE_LEVEL_UPDATE_BUY((byte) 0x38),
    PRICE_LEVEL_UPDATE_SELL((byte) 0x35);

    private static final Map<Byte, DeepMessageType> LOOKUP = new HashMap<>();

    static {
        for (final DeepMessageType value : EnumSet.allOf(DeepMessageType.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    DeepMessageType(final byte code) {
        this.code = code;
    }

    public static DeepMessageType getMessageType(final byte code) {
        return ByteEnumLookupUtil.lookup(DeepMessageType.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }
}
