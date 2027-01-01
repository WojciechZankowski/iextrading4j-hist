package pl.zankowski.iextrading4j.hist.equities.snap;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import pl.zankowski.iextrading4j.hist.api.exception.MessageException;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

public final class SnapshotRequestMessage {

    public static final int LENGTH = 59;

    private final String authenticationToken;
    private final int channelId;
    private final int sessionId;
    private final long minimumSequenceNumber;

    private SnapshotRequestMessage(
            final String authenticationToken,
            final int channelId,
            final int sessionId,
            final long minimumSequenceNumber) {
        this.authenticationToken = authenticationToken;
        this.channelId = channelId;
        this.sessionId = sessionId;
        this.minimumSequenceNumber = minimumSequenceNumber;
    }

    public static SnapshotRequestMessage create(final byte[] bytes) {
        validate(bytes, LENGTH);
        if (bytes[2] != EquitySnapshotMessageType.SNAPSHOT_REQUEST.getCode()) {
            throw new MessageException("Invalid SnapshotRequest message type.");
        }
        final String token = new String(bytes, 3, 40, StandardCharsets.US_ASCII).trim();
        final int channelId = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 43, 47));
        final int sessionId = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 47, 51));
        final long sequence = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 51, 59));
        return new SnapshotRequestMessage(token, channelId, sessionId, sequence);
    }

    public String getAuthenticationToken() {
        return authenticationToken;
    }

    public int getChannelId() {
        return channelId;
    }

    public int getSessionId() {
        return sessionId;
    }

    public long getMinimumSequenceNumber() {
        return minimumSequenceNumber;
    }

    private static void validate(final byte[] bytes, final int length) {
        if (bytes == null) {
            throw new MessageException("Snapshot message is null.");
        }
        if (bytes.length < length) {
            throw new MessageException("Snapshot message requires " + length + " bytes.");
        }
    }
}
