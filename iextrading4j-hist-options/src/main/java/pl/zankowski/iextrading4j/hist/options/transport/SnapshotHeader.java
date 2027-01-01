package pl.zankowski.iextrading4j.hist.options.transport;

import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeParser;
import pl.zankowski.iextrading4j.hist.options.sbe.SbeHeader;

public final class SnapshotHeader extends OptionsTransportPacket {
    private final int snapshotId;
    private final int currentPacketNumber;
    private final int totalPacketCount;
    private final long asOfSequenceNumber;

    private SnapshotHeader(
            final SbeHeader header,
            final int snapshotId,
            final int currentPacketNumber,
            final int totalPacketCount,
            final long asOfSequenceNumber) {
        super(header);
        this.snapshotId = snapshotId;
        this.currentPacketNumber = currentPacketNumber;
        this.totalPacketCount = totalPacketCount;
        this.asOfSequenceNumber = asOfSequenceNumber;
    }

    public static SnapshotHeader create(final byte[] bytes) {
        if (bytes == null || bytes.length < 28) {
            throw new IllegalArgumentException("SnapshotHeader requires 28 bytes.");
        }
        final SbeHeader header = SbeHeader.create(bytes);
        if (header.getTemplateId() != 601) {
            throw new IllegalArgumentException("Invalid SnapshotHeader template.");
        }
        return new SnapshotHeader(
                header,
                OptionsSbeParser.readUnsignedInt(bytes, 8),
                OptionsSbeParser.readUnsignedInt(bytes, 12),
                OptionsSbeParser.readUnsignedInt(bytes, 16),
                OptionsSbeParser.readUnsignedLong(bytes, 20));
    }

    public int getSnapshotId() {
        return snapshotId;
    }

    public int getCurrentPacketNumber() {
        return currentPacketNumber;
    }

    public int getTotalPacketCount() {
        return totalPacketCount;
    }

    public long getAsOfSequenceNumber() {
        return asOfSequenceNumber;
    }
}
