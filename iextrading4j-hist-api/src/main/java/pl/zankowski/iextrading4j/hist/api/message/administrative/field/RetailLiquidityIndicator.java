package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum RetailLiquidityIndicator implements ByteEnum {

    NOT_APPLICABLE((byte) 0x20),
    BUY_INTEREST((byte) 0x41),
    SELL_INTEREST((byte) 0x42),
    BUY_AND_SELL_INTEREST((byte) 0x43);

    private static final Map<Byte, RetailLiquidityIndicator> LOOKUP = new HashMap<>();

    static {
        for (final RetailLiquidityIndicator value : EnumSet.allOf(RetailLiquidityIndicator.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    RetailLiquidityIndicator(final byte code) {
        this.code = code;
    }

    public static RetailLiquidityIndicator getRetailLiquidityIndicator(final byte code) {
        return lookup(RetailLiquidityIndicator.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }

}
