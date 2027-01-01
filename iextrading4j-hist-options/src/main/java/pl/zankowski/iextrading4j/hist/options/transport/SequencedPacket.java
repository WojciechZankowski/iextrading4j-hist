package pl.zankowski.iextrading4j.hist.options.transport;

import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeParser;
import pl.zankowski.iextrading4j.hist.options.sbe.SbeHeader;

import java.util.ArrayList;
import java.util.List;

public final class SequencedPacket extends OptionsTransportPacket {
    private final int channelId;
    private final long sequenceNumber;
    private final long sequenceTime;
    private final List<byte[]> messages;

    private SequencedPacket(final SbeHeader header, final int channelId,
                            final long sequenceNumber, final long sequenceTime,
                            final List<byte[]> messages) {
        super(header);
        this.channelId = channelId;
        this.sequenceNumber = sequenceNumber;
        this.sequenceTime = sequenceTime;
        this.messages = messages;
    }

    public static SequencedPacket create(final byte[] bytes) {
        if (bytes == null || bytes.length < 36) {
            throw new IllegalArgumentException("Sequenced packet requires a header and fields.");
        }
        final SbeHeader header = SbeHeader.create(bytes);
        if (header.getTemplateId() != 301) {
            throw new IllegalArgumentException("Invalid SequencedPacket template.");
        }
        final int channelId = OptionsSbeParser.readUnsignedInt(bytes, 8);
        final long sequenceNumber = OptionsSbeParser.readUnsignedLong(bytes, 12);
        final long sequenceTime = OptionsSbeParser.readUnsignedLong(bytes, 20);
        final int count = bytes[29] & 0xff;
        int offset = 30;
        final List<byte[]> messages = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            if (offset + 2 > bytes.length) {
                throw new IllegalArgumentException("Truncated options message group.");
            }
            final int length = (bytes[offset] & 0xff) | ((bytes[offset + 1] & 0xff) << 8);
            offset += 2;
            if (offset + length > bytes.length) {
                throw new IllegalArgumentException("Truncated options SBE payload.");
            }
            final byte[] message = copy(bytes, offset, length);
            messages.add(message);
            offset += length;
        }
        return new SequencedPacket(header, channelId, sequenceNumber,
                sequenceTime, messages);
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

    public List<byte[]> getMessages() {
        return new ArrayList<>(messages);
    }
}
