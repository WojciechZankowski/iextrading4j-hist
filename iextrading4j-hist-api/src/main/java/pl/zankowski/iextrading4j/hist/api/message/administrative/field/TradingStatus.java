package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum TradingStatus implements ByteEnum {

    TRADING_HALTED((byte) 0x48),
    ORDER_ACCEPTANCE_PERIOD((byte) 0x4f),
    ORDER_ACCEPTANCE_PERIOD_ON_IEX((byte) 0x50),
    TRADING_ON_IEX((byte) 0x54);

    private static final Map<Byte, TradingStatus> LOOKUP = new HashMap<>();

    static {
        for (final TradingStatus value : EnumSet.allOf(TradingStatus.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    TradingStatus(final byte code) {
        this.code = code;
    }

    public static TradingStatus getTradingStatus(final byte code) {
        return lookup(TradingStatus.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }

}
