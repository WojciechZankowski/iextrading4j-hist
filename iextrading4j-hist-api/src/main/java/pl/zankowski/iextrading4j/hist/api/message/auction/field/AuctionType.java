package pl.zankowski.iextrading4j.hist.api.message.auction.field;

import pl.zankowski.iextrading4j.hist.api.ByteEnum;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static pl.zankowski.iextrading4j.hist.api.util.ByteEnumLookupUtil.lookup;

public enum AuctionType implements ByteEnum {

    OPENING_AUCTION((byte) 0x4f),
    CLOSING_AUCTION((byte) 0x43),
    IPO_AUCTION((byte) 0x49),
    HALT_AUCTION((byte) 0x48),
    VOLATILITY_AUCTION((byte) 0x56);

    private static final Map<Byte, AuctionType> LOOKUP = new HashMap<>();

    static {
        for (final AuctionType value : EnumSet.allOf(AuctionType.class))
            LOOKUP.put(value.getCode(), value);
    }

    private final byte code;

    AuctionType(final byte code) {
        this.code = code;
    }

    public static AuctionType getAuctionType(final byte code) {
        return lookup(AuctionType.class, LOOKUP, code);
    }

    @Override
    public byte getCode() {
        return code;
    }
}
