package pl.zankowski.iextrading4j.hist.api.message;

import pl.zankowski.iextrading4j.hist.api.exception.MessageException;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class SegmentParser {

    private SegmentParser() {
    }

    public interface MessageResolver<M extends Message> {
        M resolve(byte[] bytes);
    }

    public static MessageHeader parseHeader(final byte[] packet) {
        if (packet == null) {
            throw new MessageException("Failed to parse segment. Packet is null.");
        }
        if (packet.length < MessageHeader.LENGTH) {
            throw new MessageException("Failed to parse segment. Header requires 40 bytes.");
        }
        return MessageHeader.createIEXMessageHeader(
                Arrays.copyOfRange(packet, 0, MessageHeader.LENGTH));
    }

    public static <M extends Message> List<M> parseMessages(
            final byte[] packet,
            final MessageResolver<M> resolver) {
        if (packet == null) {
            throw new MessageException("Failed to parse segment. Packet is null.");
        }
        if (resolver == null) {
            throw new MessageException("Failed to parse segment. Message resolver is null.");
        }

        final MessageHeader header = parseHeader(packet);
        final int messageCount = header.getMessageCount() & 0xffff;
        final List<M> messages = new ArrayList<>(messageCount);
        int offset = MessageHeader.LENGTH;

        for (int i = 0; i < messageCount; i++) {
            if (offset + 2 > packet.length) {
                throw new MessageException(
                        "Failed to parse segment. Truncated message length at message " + i + ".");
            }

            final int messageLength = ByteConverter.convertBytesToUnsignedShort(
                    Arrays.copyOfRange(packet, offset, offset + 2));
            offset += 2;

            if (messageLength == 0) {
                throw new MessageException(
                        "Failed to parse segment. Message " + i + " has zero length.");
            }
            if (offset + messageLength > packet.length) {
                throw new MessageException(
                        "Failed to parse segment. Truncated message " + i
                                + ": expected " + messageLength + " bytes.");
            }

            final byte[] messageBytes = Arrays.copyOfRange(
                    packet, offset, offset + messageLength);
            try {
                messages.add(resolver.resolve(messageBytes));
            } catch (IllegalArgumentException exception) {
                throw new MessageException(
                        "Failed to parse segment. Unsupported or invalid message "
                                + i + ": " + exception.getMessage());
            }
            offset += messageLength;
        }

        return messages;
    }
}
