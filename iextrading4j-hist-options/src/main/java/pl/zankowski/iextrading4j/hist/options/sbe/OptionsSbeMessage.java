package pl.zankowski.iextrading4j.hist.options.sbe;

import java.util.Arrays;

public class OptionsSbeMessage {
    private final SbeHeader header;
    private final long time;
    private final int instrumentId;
    private final byte[] payload;

    protected OptionsSbeMessage(final SbeHeader header, final long time,
                                final int instrumentId, final byte[] payload) {
        this.header = header;
        this.time = time;
        this.instrumentId = instrumentId;
        this.payload = Arrays.copyOf(payload, payload.length);
    }

    public SbeHeader getHeader() {
        return header;
    }

    public long getTime() {
        return time;
    }

    public int getInstrumentId() {
        return instrumentId;
    }

    public byte[] getPayload() {
        return Arrays.copyOf(payload, payload.length);
    }
}
