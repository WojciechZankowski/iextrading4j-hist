package pl.zankowski.iextrading4j.hist.options.transport;

import pl.zankowski.iextrading4j.hist.options.sbe.SbeHeader;

import java.util.Arrays;

public abstract class OptionsTransportPacket {
    private final SbeHeader header;

    protected OptionsTransportPacket(final SbeHeader header) {
        this.header = header;
    }

    public SbeHeader getHeader() {
        return header;
    }

    protected static byte[] copy(final byte[] bytes, final int offset, final int length) {
        return Arrays.copyOfRange(bytes, offset, offset + length);
    }
}
