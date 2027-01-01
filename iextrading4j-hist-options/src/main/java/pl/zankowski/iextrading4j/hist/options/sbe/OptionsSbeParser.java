package pl.zankowski.iextrading4j.hist.options.sbe;

import pl.zankowski.iextrading4j.hist.options.tops.QuoteUpdateNoCustomerInterestMessage;
import pl.zankowski.iextrading4j.hist.options.tops.QuoteUpdateCustomerInterestMessage;
import pl.zankowski.iextrading4j.hist.options.deep.AddOrderMessage;
import pl.zankowski.iextrading4j.hist.options.deep.ModifyOrderMessage;

public final class OptionsSbeParser {

    private OptionsSbeParser() {
    }

    public static OptionsSbeMessage parse(final byte[] bytes) {
        final SbeHeader header = SbeHeader.create(bytes);
        switch (header.getTemplateId() & 0xffff) {
            case 200:
                return QuoteUpdateNoCustomerInterestMessage.create(bytes);
            case 201:
                return QuoteUpdateCustomerInterestMessage.create(bytes);
            case 100:
            case 101:
                return AddOrderMessage.create(bytes);
            case 102:
                return ModifyOrderMessage.create(bytes);
            default:
                return new OptionsSbeMessage(
                        header,
                        readUnsignedLong(bytes, 8),
                        readUnsignedInt(bytes, 16),
                        bytes);
        }
    }

    public static long readUnsignedLong(final byte[] bytes, final int offset) {
        if (bytes == null || bytes.length < offset + 8) {
            throw new IllegalArgumentException("Truncated UINT64 field.");
        }
        long result = 0;
        for (int i = 7; i >= 0; i--) {
            result = (result << 8) | (bytes[offset + i] & 0xffL);
        }
        return result;
    }

    public static int readUnsignedInt(final byte[] bytes, final int offset) {
        if (bytes == null || bytes.length < offset + 4) {
            throw new IllegalArgumentException("Truncated UINT32 field.");
        }
        return (bytes[offset] & 0xff)
                | ((bytes[offset + 1] & 0xff) << 8)
                | ((bytes[offset + 2] & 0xff) << 16)
                | ((bytes[offset + 3] & 0xff) << 24);
    }

    public static long readPrice(final byte[] bytes, final int offset) {
        return readUnsignedLong(bytes, offset);
    }
}
