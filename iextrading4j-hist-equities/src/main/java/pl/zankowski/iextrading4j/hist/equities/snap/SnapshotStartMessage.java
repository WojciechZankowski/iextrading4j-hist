package pl.zankowski.iextrading4j.hist.equities.snap;

import pl.zankowski.iextrading4j.hist.api.exception.MessageException;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

import java.util.Arrays;

public final class SnapshotStartMessage {
    public static final int LENGTH = 11;

    private final long snapshotLength;

    private SnapshotStartMessage(final long snapshotLength) {
        this.snapshotLength = snapshotLength;
    }

    public static SnapshotStartMessage create(final byte[] bytes) {
        if (bytes == null || bytes.length < LENGTH) {
            throw new MessageException("SnapshotStart message requires 11 bytes.");
        }
        if (bytes[2] != EquitySnapshotMessageType.SNAPSHOT_START.getCode()) {
            throw new MessageException("Invalid SnapshotStart message type.");
        }
        return new SnapshotStartMessage(
                ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 3, 11)));
    }

    public long getSnapshotLength() {
        return snapshotLength;
    }
}
