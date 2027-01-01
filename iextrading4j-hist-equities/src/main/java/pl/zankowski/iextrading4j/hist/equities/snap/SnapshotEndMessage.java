package pl.zankowski.iextrading4j.hist.equities.snap;

import pl.zankowski.iextrading4j.hist.api.exception.MessageException;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

import java.util.Arrays;

public final class SnapshotEndMessage {
    public static final int LENGTH = 11;

    private final long snapshotSequenceNumber;

    private SnapshotEndMessage(final long snapshotSequenceNumber) {
        this.snapshotSequenceNumber = snapshotSequenceNumber;
    }

    public static SnapshotEndMessage create(final byte[] bytes) {
        if (bytes == null || bytes.length < LENGTH) {
            throw new MessageException("SnapshotEnd message requires 11 bytes.");
        }
        if (bytes[2] != EquitySnapshotMessageType.SNAPSHOT_END.getCode()) {
            throw new MessageException("Invalid SnapshotEnd message type.");
        }
        return new SnapshotEndMessage(
                ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 3, 11)));
    }

    public long getSnapshotSequenceNumber() {
        return snapshotSequenceNumber;
    }
}
