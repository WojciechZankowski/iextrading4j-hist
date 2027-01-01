package pl.zankowski.iextrading4j.hist.options.transport;

import pl.zankowski.iextrading4j.hist.options.sbe.SbeHeader;

public final class OptionsTransportParser {

    private OptionsTransportParser() {
    }

    public static OptionsTransportPacket parse(final byte[] bytes) {
        final SbeHeader header = SbeHeader.create(bytes);
        switch (header.getTemplateId() & 0xffff) {
            case 301:
                return SequencedPacket.create(bytes);
            case 302:
                return SessionShutdown.create(bytes);
            case 303:
                return SequenceNumberReset.create(bytes);
            case 601:
                return SnapshotHeader.create(bytes);
            default:
                throw new IllegalArgumentException(
                        "Unsupported options transport template: " + header.getTemplateId());
        }
    }
}
