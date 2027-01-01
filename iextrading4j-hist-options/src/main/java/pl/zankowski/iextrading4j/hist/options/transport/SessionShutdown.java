package pl.zankowski.iextrading4j.hist.options.transport;

import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeParser;
import pl.zankowski.iextrading4j.hist.options.sbe.SbeHeader;

public final class SessionShutdown extends OptionsTransportPacket {
    private final int channelId;
    private final long sequenceNumber;

    private SessionShutdown(final SbeHeader header, final int channelId,
                            final long sequenceNumber) {
        super(header);
        this.channelId = channelId;
        this.sequenceNumber = sequenceNumber;
    }

    public static SessionShutdown create(final byte[] bytes) {
        if (bytes == null || bytes.length < 20) {
            throw new IllegalArgumentException("SessionShutdown requires 20 bytes.");
        }
        final SbeHeader header = SbeHeader.create(bytes);
        if (header.getTemplateId() != 302) {
            throw new IllegalArgumentException("Invalid SessionShutdown template.");
        }
        return new SessionShutdown(header,
                OptionsSbeParser.readUnsignedInt(bytes, 8),
                OptionsSbeParser.readUnsignedLong(bytes, 12));
    }

    public int getChannelId() {
        return channelId;
    }

    public long getSequenceNumber() {
        return sequenceNumber;
    }
}
