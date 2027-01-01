package pl.zankowski.iextrading4j.hist.api.message;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum MessageProtocol {

    TOPS_1_5(0x8002),
    TOPS_1_6(0x8003),
    DEEP(0x8004),
    DEEP_PLUS(0x8005);

    private static final Map<Integer, MessageProtocol> LOOKUP = new HashMap<>();

    static {
        for (final MessageProtocol value : EnumSet.allOf(MessageProtocol.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final int code;

    MessageProtocol(final int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static MessageProtocol getMessageProtocol(final int code) {
        final MessageProtocol value = LOOKUP.get(code);
        if (value == null) {
            throw new IllegalArgumentException("Unknown value: " + code + " for enum MessageProtocol");
        }
        return value;
    }
}
