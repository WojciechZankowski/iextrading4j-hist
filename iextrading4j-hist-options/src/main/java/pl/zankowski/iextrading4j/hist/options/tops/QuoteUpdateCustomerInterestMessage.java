package pl.zankowski.iextrading4j.hist.options.tops;

import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeMessage;
import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeParser;
import pl.zankowski.iextrading4j.hist.options.sbe.SbeHeader;

public final class QuoteUpdateCustomerInterestMessage extends OptionsSbeMessage {
    public static final int LENGTH = 53;

    private final int bidSize;
    private final int bidCustomerSize;
    private final long bidPrice;
    private final int askSize;
    private final int askCustomerSize;
    private final long askPrice;
    private final byte status;

    private QuoteUpdateCustomerInterestMessage(final SbeHeader header, final long time,
                                               final int instrumentId, final byte[] payload,
                                               final int bidSize, final int bidCustomerSize,
                                               final long bidPrice, final int askSize,
                                               final int askCustomerSize, final long askPrice,
                                               final byte status) {
        super(header, time, instrumentId, payload);
        this.bidSize = bidSize;
        this.bidCustomerSize = bidCustomerSize;
        this.bidPrice = bidPrice;
        this.askSize = askSize;
        this.askCustomerSize = askCustomerSize;
        this.askPrice = askPrice;
        this.status = status;
    }

    public static QuoteUpdateCustomerInterestMessage create(final byte[] bytes) {
        if (bytes == null || bytes.length < LENGTH) {
            throw new IllegalArgumentException("Options customer quote update requires 53 bytes.");
        }
        final SbeHeader header = SbeHeader.create(bytes);
        if (header.getTemplateId() != 201) {
            throw new IllegalArgumentException("Invalid customer quote template.");
        }
        return new QuoteUpdateCustomerInterestMessage(
                header,
                OptionsSbeParser.readUnsignedLong(bytes, 8),
                OptionsSbeParser.readUnsignedInt(bytes, 16),
                bytes,
                OptionsSbeParser.readUnsignedInt(bytes, 20),
                OptionsSbeParser.readUnsignedInt(bytes, 24),
                OptionsSbeParser.readPrice(bytes, 28),
                OptionsSbeParser.readUnsignedInt(bytes, 36),
                OptionsSbeParser.readUnsignedInt(bytes, 40),
                OptionsSbeParser.readPrice(bytes, 44),
                bytes[52]);
    }

    public int getBidSize() { return bidSize; }
    public int getBidCustomerSize() { return bidCustomerSize; }
    public long getBidPrice() { return bidPrice; }
    public int getAskSize() { return askSize; }
    public int getAskCustomerSize() { return askCustomerSize; }
    public long getAskPrice() { return askPrice; }
    public byte getStatus() { return status; }
}
