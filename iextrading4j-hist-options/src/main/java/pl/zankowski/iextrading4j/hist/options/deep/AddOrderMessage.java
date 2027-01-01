package pl.zankowski.iextrading4j.hist.options.deep;

import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeMessage;
import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeParser;
import pl.zankowski.iextrading4j.hist.options.sbe.SbeHeader;

public final class AddOrderMessage extends OptionsSbeMessage {
    private final long orderId;
    private final byte side;
    private final long price;
    private final int contracts;

    private AddOrderMessage(
            final SbeHeader header,
            final long time,
            final int instrumentId,
            final byte[] payload,
            final long orderId,
            final byte side,
            final long price,
            final int contracts) {
        super(header, time, instrumentId, payload);
        this.orderId = orderId;
        this.side = side;
        this.price = price;
        this.contracts = contracts;
    }

    public static AddOrderMessage create(final byte[] bytes) {
        if (bytes == null || bytes.length < 41) {
            throw new IllegalArgumentException("Options add-order requires 41 bytes.");
        }
        final SbeHeader header = SbeHeader.create(bytes);
        if (header.getTemplateId() != 100 && header.getTemplateId() != 101) {
            throw new IllegalArgumentException("Invalid options add-order template.");
        }
        return new AddOrderMessage(
                header,
                OptionsSbeParser.readUnsignedLong(bytes, 8),
                OptionsSbeParser.readUnsignedInt(bytes, 16),
                bytes,
                OptionsSbeParser.readUnsignedLong(bytes, 20),
                bytes[28],
                OptionsSbeParser.readPrice(bytes, 29),
                OptionsSbeParser.readUnsignedInt(bytes, 37));
    }

    public long getOrderId() {
        return orderId;
    }

    public byte getSide() {
        return side;
    }

    public long getPrice() {
        return price;
    }

    public int getContracts() {
        return contracts;
    }
}
