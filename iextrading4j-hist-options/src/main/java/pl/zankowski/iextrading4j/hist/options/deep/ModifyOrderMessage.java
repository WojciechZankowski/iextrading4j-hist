package pl.zankowski.iextrading4j.hist.options.deep;

import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeMessage;
import pl.zankowski.iextrading4j.hist.options.sbe.OptionsSbeParser;
import pl.zankowski.iextrading4j.hist.options.sbe.SbeHeader;

public final class ModifyOrderMessage extends OptionsSbeMessage {
    private final long orderId;
    private final long price;
    private final int contracts;
    private final byte modFlag;

    private ModifyOrderMessage(
            final SbeHeader header,
            final long time,
            final int instrumentId,
            final byte[] payload,
            final long orderId,
            final long price,
            final int contracts,
            final byte modFlag) {
        super(header, time, instrumentId, payload);
        this.orderId = orderId;
        this.price = price;
        this.contracts = contracts;
        this.modFlag = modFlag;
    }

    public static ModifyOrderMessage create(final byte[] bytes) {
        if (bytes == null || bytes.length < 41) {
            throw new IllegalArgumentException("Options modify-order requires 41 bytes.");
        }
        final SbeHeader header = SbeHeader.create(bytes);
        if (header.getTemplateId() != 102) {
            throw new IllegalArgumentException("Invalid options modify-order template.");
        }
        return new ModifyOrderMessage(
                header,
                OptionsSbeParser.readUnsignedLong(bytes, 8),
                OptionsSbeParser.readUnsignedInt(bytes, 16),
                bytes,
                OptionsSbeParser.readUnsignedLong(bytes, 20),
                OptionsSbeParser.readPrice(bytes, 28),
                OptionsSbeParser.readUnsignedInt(bytes, 36),
                bytes[40]);
    }

    public long getOrderId() {
        return orderId;
    }

    public long getPrice() {
        return price;
    }

    public int getContracts() {
        return contracts;
    }

    public byte getModFlag() {
        return modFlag;
    }
}
