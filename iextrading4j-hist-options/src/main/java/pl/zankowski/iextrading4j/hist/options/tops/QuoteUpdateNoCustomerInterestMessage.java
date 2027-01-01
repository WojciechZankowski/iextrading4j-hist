package pl.zankowski.iextrading4j.hist.options.tops;

import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeMessage;
import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeParser;
import pl.zankowski.iextrading4j.hist.options.sbe.SbeHeader;

public final class QuoteUpdateNoCustomerInterestMessage extends OptionsSbeMessage {

    public static final int LENGTH = 45;

    private final int bidSize;
    private final long bidPrice;
    private final int askSize;
    private final long askPrice;
    private final byte status;

    private QuoteUpdateNoCustomerInterestMessage(final SbeHeader header, final long time,
                                                 final int instrumentId, final byte[] payload,
                                                 final int bidSize, final long bidPrice,
                                                 final int askSize, final long askPrice,
                                                 final byte status) {
        super(header, time, instrumentId, payload);
        this.bidSize = bidSize;
        this.bidPrice = bidPrice;
        this.askSize = askSize;
        this.askPrice = askPrice;
        this.status = status;
    }

    public static QuoteUpdateNoCustomerInterestMessage create(final byte[] bytes) {
        if (bytes == null || bytes.length < LENGTH) {
            throw new IllegalArgumentException("Options quote update requires 45 bytes.");
        }
        final SbeHeader header = SbeHeader.create(bytes);
        if (header.getSchemaId() != 10000 || header.getTemplateId() != 200) {
            throw new IllegalArgumentException("Invalid no-customer quote template.");
        }
        return new QuoteUpdateNoCustomerInterestMessage(
                header,
                OptionsSbeParser.readUnsignedLong(bytes, 8),
                OptionsSbeParser.readUnsignedInt(bytes, 16),
                bytes,
                OptionsSbeParser.readUnsignedInt(bytes, 20),
                OptionsSbeParser.readPrice(bytes, 24),
                OptionsSbeParser.readUnsignedInt(bytes, 32),
                OptionsSbeParser.readPrice(bytes, 36),
                bytes[44]);
    }

    public int getBidSize() {
        return bidSize;
    }

    public long getBidPrice() {
        return bidPrice;
    }

    public int getAskSize() {
        return askSize;
    }

    public long getAskPrice() {
        return askPrice;
    }

    public byte getStatus() {
        return status;
    }
}
