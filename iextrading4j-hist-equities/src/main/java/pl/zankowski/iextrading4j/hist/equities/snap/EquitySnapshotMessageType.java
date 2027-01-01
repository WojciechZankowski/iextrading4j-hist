package pl.zankowski.iextrading4j.hist.equities.snap;

public enum EquitySnapshotMessageType {
    SNAPSHOT_REQUEST((byte) 0x72),
    ERROR_RESPONSE((byte) 0x65),
    SNAPSHOT_START((byte) 0x73),
    SNAPSHOT_DATA((byte) 0x64),
    SNAPSHOT_END((byte) 0x78);

    private final byte code;

    EquitySnapshotMessageType(final byte code) {
        this.code = code;
    }

    public byte getCode() {
        return code;
    }

    public static EquitySnapshotMessageType fromCode(final byte code) {
        for (final EquitySnapshotMessageType value : values()) {
            if (value.code == code) {
                return value;
            }
        }
        throw new IllegalArgumentException(
                "Unsupported equity snapshot message type: " + String.format("0x%02X", code));
    }
}
