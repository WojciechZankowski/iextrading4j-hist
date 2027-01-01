package pl.zankowski.iextrading4j.hist.options.sbe;

public enum OptionsTemplate {
    UNDERLYING_REF_DATA(1),
    SYMBOL_MAPPING(2),
    INSTRUMENT_CLEAR(3),
    TRADING_STATUS(4),
    OPTIONS_AUCTION_SUMMARY(5),
    AUCTION_WIDTH_UPDATE(6),
    LIQUIDITY_EVENT(7),
    LIQUIDITY_EVENT_EXECUTION(8),
    LIQUIDITY_EVENT_CANCEL(9),
    ADD_ORDER_NON_CUSTOMER(100),
    ADD_ORDER_CUSTOMER(101),
    MODIFY_ORDER(102),
    DELETE_ORDER(103),
    ORDER_EXECUTION(104),
    TRADE_BREAK(105),
    QUOTE_UPDATE_NO_CUSTOMER(200),
    QUOTE_UPDATE_CUSTOMER(201),
    TRADE(202),
    TRADE_CORRECTION(203),
    TOPS_TRADE_BREAK(204),
    SEQUENCED_PACKET(301),
    SESSION_SHUTDOWN(302),
    SEQUENCE_NUMBER_RESET(303),
    SNAPSHOT_HEADER(601);

    private final int id;

    OptionsTemplate(final int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public static OptionsTemplate fromId(final int id) {
        for (final OptionsTemplate value : values()) {
            if (value.id == id) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unsupported options SBE template: " + id);
    }

    public static boolean isKnown(final int id) {
        for (final OptionsTemplate value : values()) {
            if (value.id == id) {
                return true;
            }
        }
        return false;
    }
}
