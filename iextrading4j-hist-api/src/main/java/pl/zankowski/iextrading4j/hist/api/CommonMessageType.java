package pl.zankowski.iextrading4j.hist.api;

import pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public enum CommonMessageType implements MessageTypeCode {

    TRADE_REPORT((byte) 0x54),
    TRADE_BREAK((byte) 0x42),
    SYSTEM_EVENT((byte) 0x53),
    SECURITY_DIRECTORY((byte) 0x44),
    TRADING_STATUS((byte) 0x48),
    OPERATIONAL_HALT_STATUS((byte) 0x4f),
    SHORT_SALE_PRICE_TEST_STATUS((byte) 0x50),
    SECURITY_EVENT((byte) 0x45),
    OFFICIAL_PRICE_MESSAGE((byte) 0x58),
    AUCTION_INFORMATION((byte) 0x41),
    RETAIL_LIQUIDITY_INDICATOR((byte) 0x49);

    private static final Map<Byte, CommonMessageType> LOOKUP = new HashMap<>();

    static {
        for (final CommonMessageType value : EnumSet.allOf(CommonMessageType.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    CommonMessageType(final byte code) {
        this.code = code;
    }

    public static CommonMessageType getMessageType(final byte code) {
        return ByteEnumLookupUtil.lookup(CommonMessageType.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }
}
