package pl.zankowski.iextrading4j.hist.equities.snap;

import pl.zankowski.iextrading4j.hist.api.exception.MessageException;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class EquitySnapshotParser {

    private EquitySnapshotParser() {
    }

    public static List<Object> parse(final byte[] payload) {
        if (payload == null) {
            throw new MessageException("Snapshot payload is null.");
        }
        final List<Object> messages = new ArrayList<>();
        int offset = 0;
        while (offset < payload.length) {
            if (payload.length - offset < 3) {
                throw new MessageException("Truncated snapshot message length.");
            }
            final int length = ByteConverter.convertBytesToUnsignedShort(
                    Arrays.copyOfRange(payload, offset, offset + 2));
            final int totalLength = length + 2;
            if (length == 0 || offset + totalLength > payload.length) {
                throw new MessageException("Invalid or truncated snapshot message.");
            }
            final byte[] bytes = Arrays.copyOfRange(payload, offset, offset + totalLength);
            final EquitySnapshotMessageType type =
                    EquitySnapshotMessageType.fromCode(bytes[2]);
            switch (type) {
                case SNAPSHOT_REQUEST:
                    messages.add(SnapshotRequestMessage.create(bytes));
                    break;
                case ERROR_RESPONSE:
                    messages.add(SnapshotErrorResponse.create(bytes));
                    break;
                case SNAPSHOT_START:
                    messages.add(SnapshotStartMessage.create(bytes));
                    break;
                case SNAPSHOT_DATA:
                    messages.add(SnapshotDataMessage.create(bytes));
                    break;
                case SNAPSHOT_END:
                    messages.add(SnapshotEndMessage.create(bytes));
                    break;
                default:
                    throw new MessageException("Unsupported snapshot message type.");
            }
            offset += totalLength;
        }
        return messages;
    }
}
