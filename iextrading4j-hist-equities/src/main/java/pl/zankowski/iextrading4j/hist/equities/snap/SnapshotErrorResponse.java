package pl.zankowski.iextrading4j.hist.equities.snap;

import pl.zankowski.iextrading4j.hist.api.exception.MessageException;

public final class SnapshotErrorResponse {

    public static final int LENGTH = 4;

    private final char rejectReasonCode;

    private SnapshotErrorResponse(final char rejectReasonCode) {
        this.rejectReasonCode = rejectReasonCode;
    }

    public static SnapshotErrorResponse create(final byte[] bytes) {
        if (bytes == null) {
            throw new MessageException("Snapshot error response is null.");
        }
        if (bytes.length < LENGTH) {
            throw new MessageException("Snapshot error response requires 4 bytes.");
        }
        if (bytes[2] != EquitySnapshotMessageType.ERROR_RESPONSE.getCode()) {
            throw new MessageException("Invalid SnapshotErrorResponse message type.");
        }
        return new SnapshotErrorResponse((char) (bytes[3] & 0xff));
    }

    public char getRejectReasonCode() {
        return rejectReasonCode;
    }
}
