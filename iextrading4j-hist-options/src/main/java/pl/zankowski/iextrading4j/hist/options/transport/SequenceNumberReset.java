package pl.zankowski.iextrading4j.hist.options.transport;

import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeParser;
import pl.zankowski.iextrading4j.hist.options.sbe.SbeHeader;

public final class SequenceNumberReset extends OptionsTransportPacket {
    private final int channelId;
    private final long sequenceNumber;
    private final long sequenceTime;

    private SequenceNumberReset(final SbeHeader header, final int channelId,
                                final long sequenceNumber, final long sequenceTime) {
        super(header);
        this.channelId = channelId;
        this.sequenceNumber = sequenceNumber;
        this.sequenceTime = sequenceTime;
    }

    public static SequenceNumberReset create(final byte[] bytes) {
        if (bytes == null || bytes.length < 28) {
            throw new IllegalArgumentException("SequenceNumberReset requires 28 bytes.");
        }
        final SbeHeader header = SbeHeader.create(bytes);
        if (header.getTemplateId() != 303) {
            throw new IllegalArgumentException("Invalid SequenceNumberReset template.");
        }
        return new SequenceNumberReset(header,
                OptionsSbeParser.readUnsignedInt(bytes, 8),
                OptionsSbeParser.readUnsignedLong(bytes, 12),
                OptionsSbeParser.readUnsignedLong(bytes, 20));
    }

    public int getChannelId() {
        return channelId;
    }

    public long getSequenceNumber() {
        return sequenceNumber;
    }

    public long getSequenceTime() {
        return sequenceTime;
    }
}
