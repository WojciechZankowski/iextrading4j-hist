package pl.zankowski.iextrading4j.hist.api.message;

import pl.zankowski.iextrading4j.hist.api.exception.IEXMessageException;
import pl.zankowski.iextrading4j.hist.api.util.IEXByteConverter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class IEXSegmentParser {

    private IEXSegmentParser() {
    }

    public interface IEXMessageResolver {
        IEXMessage resolve(byte[] bytes);
    }

    public static IEXMessageHeader parseHeader(final byte[] packet) {
        if (packet == null) {
            throw new IEXMessageException("Failed to parse segment. Packet is null.");
        }
        if (packet.length < IEXMessageHeader.LENGTH) {
            throw new IEXMessageException("Failed to parse segment. Header requires 40 bytes.");
        }
        return IEXMessageHeader.createIEXMessageHeader(
                Arrays.copyOfRange(packet, 0, IEXMessageHeader.LENGTH));
    }

    public static List<IEXMessage> parseMessages(
            final byte[] packet,
            final IEXMessageResolver resolver) {
        if (packet == null) {
            throw new IEXMessageException("Failed to parse segment. Packet is null.");
        }
        if (resolver == null) {
            throw new IEXMessageException("Failed to parse segment. Message resolver is null.");
        }

        final IEXMessageHeader header = parseHeader(packet);
        final int messageCount = header.getMessageCount() & 0xffff;
        final List<IEXMessage> messages = new ArrayList<>(messageCount);
        int offset = IEXMessageHeader.LENGTH;

        for (int i = 0; i < messageCount; i++) {
            if (offset + 2 > packet.length) {
                throw new IEXMessageException(
                        "Failed to parse segment. Truncated message length at message " + i + ".");
            }

            final int messageLength = IEXByteConverter.convertBytesToUnsignedShort(
                    Arrays.copyOfRange(packet, offset, offset + 2));
            offset += 2;

            if (messageLength == 0) {
                throw new IEXMessageException(
                        "Failed to parse segment. Message " + i + " has zero length.");
            }
            if (offset + messageLength > packet.length) {
                throw new IEXMessageException(
                        "Failed to parse segment. Truncated message " + i
                                + ": expected " + messageLength + " bytes.");
            }

            final byte[] messageBytes = Arrays.copyOfRange(
                    packet, offset, offset + messageLength);
            try {
                messages.add(resolver.resolve(messageBytes));
            } catch (IllegalArgumentException exception) {
                throw new IEXMessageException(
                        "Failed to parse segment. Unsupported or invalid message "
                                + i + ": " + exception.getMessage());
            }
            offset += messageLength;
        }

        return messages;
    }
}
