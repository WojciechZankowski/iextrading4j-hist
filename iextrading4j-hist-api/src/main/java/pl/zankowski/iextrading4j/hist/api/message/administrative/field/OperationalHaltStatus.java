package pl.zankowski.iextrading4j.hist.api.message.administrative.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum OperationalHaltStatus implements ByteEnum {

    OPERATIONAL_TRADING_HALT((byte) 0x4f),
    NOT_OPERATIONAL_HALTED((byte) 0x4e);

    private static final Map<Byte, OperationalHaltStatus> LOOKUP = new HashMap<>();

    static {
        for (final OperationalHaltStatus value : EnumSet.allOf(OperationalHaltStatus.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    OperationalHaltStatus(final byte code) {
        this.code = code;
    }

    public static OperationalHaltStatus getOperationalHaltStatus(final byte code) {
        return lookup(OperationalHaltStatus.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }
}
