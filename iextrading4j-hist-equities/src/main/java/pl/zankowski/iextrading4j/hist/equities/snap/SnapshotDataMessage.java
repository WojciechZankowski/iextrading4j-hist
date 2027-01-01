package pl.zankowski.iextrading4j.hist.equities.snap;

import pl.zankowski.iextrading4j.hist.api.exception.MessageException;
import pl.zankowski.iextrading4j.hist.api.message.MessageHeader;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

import java.util.Arrays;

public final class SnapshotDataMessage {

    public static final int HEADER_OFFSET = 3;

    private final MessageHeader iexTransportHeader;
    private final int iexMessageBlockLength;
    private final byte[] iexMessageData;

    private SnapshotDataMessage(final MessageHeader iexTransportHeader,
                                final int iexMessageBlockLength,
                                final byte[] iexMessageData) {
        this.iexTransportHeader = iexTransportHeader;
        this.iexMessageBlockLength = iexMessageBlockLength;
        this.iexMessageData = iexMessageData;
    }

    public static SnapshotDataMessage create(final byte[] bytes) {
        if (bytes == null) {
            throw new MessageException("SnapshotData message is null.");
        }
        if (bytes.length < 47) {
            throw new MessageException("SnapshotData message requires an IEX-TP header.");
        }
        if (bytes[2] != EquitySnapshotMessageType.SNAPSHOT_DATA.getCode()) {
            throw new MessageException("Invalid SnapshotData message type.");
        }
        final MessageHeader header = MessageHeader.createIEXMessageHeader(
                Arrays.copyOfRange(bytes, HEADER_OFFSET, HEADER_OFFSET + MessageHeader.LENGTH));
        final int blockLength = ByteConverter.convertBytesToUnsignedShort(
                Arrays.copyOfRange(bytes, 43, 45));
        final int available = bytes.length - 45;
        if (available < blockLength) {
            throw new MessageException("Truncated SnapshotData IEX-TP message block.");
        }
        final byte[] data = Arrays.copyOfRange(bytes, 45, 45 + blockLength);
        return new SnapshotDataMessage(header, blockLength, data);
    }

    public MessageHeader getIexTransportHeader() {
        return iexTransportHeader;
    }

    public int getIexMessageBlockLength() {
        return iexMessageBlockLength;
    }

    public byte[] getIexMessageData() {
        return Arrays.copyOf(iexMessageData, iexMessageData.length);
    }
}
