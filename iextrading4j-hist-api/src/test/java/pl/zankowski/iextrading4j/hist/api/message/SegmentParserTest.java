package pl.zankowski.iextrading4j.hist.api.message;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.ByteBuffer;
import java.util.List;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.exception.MessageException;
import pl.zankowski.iextrading4j.hist.api.message.builder.MessageHeaderDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

class SegmentParserTest {

    @Test
    void shouldParseHeader() {
        final byte[] packet = MessageHeaderDataBuilder.messageHeader().getBytes();

        final MessageHeader header = SegmentParser.parseHeader(packet);

        assertThat(header).isEqualTo(MessageHeaderDataBuilder.defaultMessageHeader());
    }

    @Test
    void shouldRejectNullPacket() {
        assertThatThrownBy(() -> SegmentParser.parseHeader(null))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("Packet is null");
    }

    @Test
    void shouldRejectTruncatedHeader() {
        assertThatThrownBy(() -> SegmentParser.parseHeader(new byte[MessageHeader.LENGTH - 1]))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("Header requires 40 bytes");
    }

    @Test
    void shouldParseOneMessage() {
        final byte[] packet = packet((short) 1, new byte[] {CommonMessageType.SYSTEM_EVENT.getCode()}, true);

        final List<Message> messages =
                SegmentParser.parseMessages(packet, bytes -> new TestMessage(CommonMessageType.SYSTEM_EVENT));

        assertThat(messages).hasSize(1);
        assertThat(messages.get(0).getMessageType()).isEqualTo(CommonMessageType.SYSTEM_EVENT);
    }

    @Test
    void shouldRejectNullResolver() {
        final byte[] packet = packet((short) 1, new byte[] {CommonMessageType.SYSTEM_EVENT.getCode()}, true);

        assertThatThrownBy(() -> SegmentParser.parseMessages(packet, null))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("resolver is null");
    }

    @Test
    void shouldRejectTruncatedMessageLength() {
        final byte[] packet = MessageHeaderDataBuilder.messageHeader()
                .withMessageCount((short) 1)
                .getBytes();

        assertThatThrownBy(() ->
                        SegmentParser.parseMessages(packet, bytes -> new TestMessage(CommonMessageType.SYSTEM_EVENT)))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("Truncated message length");
    }

    @Test
    void shouldRejectZeroLengthMessage() {
        final byte[] packet = packet((short) 1, new byte[0], true);

        assertThatThrownBy(() ->
                        SegmentParser.parseMessages(packet, bytes -> new TestMessage(CommonMessageType.SYSTEM_EVENT)))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("zero length");
    }

    @Test
    void shouldRejectTruncatedMessageBody() {
        final byte[] packet = packet((short) 1, new byte[] {CommonMessageType.SYSTEM_EVENT.getCode()}, false);

        assertThatThrownBy(() ->
                        SegmentParser.parseMessages(packet, bytes -> new TestMessage(CommonMessageType.SYSTEM_EVENT)))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("Truncated message");
    }

    @Test
    void shouldWrapUnsupportedResolverFailure() {
        final byte[] packet = packet((short) 1, new byte[] {(byte) 0x7f}, true);

        assertThatThrownBy(() -> SegmentParser.parseMessages(packet, bytes -> {
                    throw new IllegalArgumentException("Unknown message type");
                }))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("Unsupported or invalid message")
                .hasMessageContaining("Unknown message type");
    }

    private byte[] packet(final short messageCount, final byte[] message, final boolean completeLength) {
        final byte[] header = MessageHeaderDataBuilder.messageHeader()
                .withMessageCount(messageCount)
                .getBytes();
        final int declaredLength = completeLength ? message.length : message.length + 1;
        final ByteBuffer buffer = ByteBuffer.allocate(MessageHeader.LENGTH + 2 + message.length);
        buffer.put(header);
        buffer.put(ByteTestUtil.convert((short) declaredLength));
        buffer.put(message);
        return buffer.array();
    }

    private static final class TestMessage extends AbstractMessage {
        private TestMessage(final MessageTypeCode messageType) {
            super(messageType);
        }
    }
}
