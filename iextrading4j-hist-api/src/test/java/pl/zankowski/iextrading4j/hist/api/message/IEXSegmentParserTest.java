package pl.zankowski.iextrading4j.hist.api.message;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.IEXMessageType;
import pl.zankowski.iextrading4j.hist.api.exception.IEXMessageException;
import pl.zankowski.iextrading4j.hist.api.message.builder.IEXMessageHeaderDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.IEXByteTestUtil;

import java.nio.ByteBuffer;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class IEXSegmentParserTest {

    @Test
    void shouldParseHeader() {
        final byte[] packet = IEXMessageHeaderDataBuilder.messageHeader().getBytes();

        final IEXMessageHeader header = IEXSegmentParser.parseHeader(packet);

        assertThat(header).isEqualTo(IEXMessageHeaderDataBuilder.defaultMessageHeader());
    }

    @Test
    void shouldRejectNullPacket() {
        assertThatThrownBy(() -> IEXSegmentParser.parseHeader(null))
                .isInstanceOf(IEXMessageException.class)
                .hasMessageContaining("Packet is null");
    }

    @Test
    void shouldRejectTruncatedHeader() {
        assertThatThrownBy(() -> IEXSegmentParser.parseHeader(new byte[IEXMessageHeader.LENGTH - 1]))
                .isInstanceOf(IEXMessageException.class)
                .hasMessageContaining("Header requires 40 bytes");
    }

    @Test
    void shouldParseOneMessage() {
        final byte[] packet = packet((short) 1, new byte[]{IEXMessageType.SYSTEM_EVENT.getCode()}, true);

        final List<IEXMessage> messages = IEXSegmentParser.parseMessages(
                packet, bytes -> new TestMessage(IEXMessageType.SYSTEM_EVENT));

        assertThat(messages).hasSize(1);
        assertThat(messages.get(0).getMessageType()).isEqualTo(IEXMessageType.SYSTEM_EVENT);
    }

    @Test
    void shouldRejectNullResolver() {
        final byte[] packet = packet((short) 1, new byte[]{IEXMessageType.SYSTEM_EVENT.getCode()}, true);

        assertThatThrownBy(() -> IEXSegmentParser.parseMessages(packet, null))
                .isInstanceOf(IEXMessageException.class)
                .hasMessageContaining("resolver is null");
    }

    @Test
    void shouldRejectTruncatedMessageLength() {
        final byte[] packet = IEXMessageHeaderDataBuilder.messageHeader()
                .withMessageCount((short) 1)
                .getBytes();

        assertThatThrownBy(() -> IEXSegmentParser.parseMessages(packet, bytes -> new TestMessage(IEXMessageType.SYSTEM_EVENT)))
                .isInstanceOf(IEXMessageException.class)
                .hasMessageContaining("Truncated message length");
    }

    @Test
    void shouldRejectZeroLengthMessage() {
        final byte[] packet = packet((short) 1, new byte[0], true);

        assertThatThrownBy(() -> IEXSegmentParser.parseMessages(packet, bytes -> new TestMessage(IEXMessageType.SYSTEM_EVENT)))
                .isInstanceOf(IEXMessageException.class)
                .hasMessageContaining("zero length");
    }

    @Test
    void shouldRejectTruncatedMessageBody() {
        final byte[] packet = packet((short) 1, new byte[]{IEXMessageType.SYSTEM_EVENT.getCode()}, false);

        assertThatThrownBy(() -> IEXSegmentParser.parseMessages(packet, bytes -> new TestMessage(IEXMessageType.SYSTEM_EVENT)))
                .isInstanceOf(IEXMessageException.class)
                .hasMessageContaining("Truncated message");
    }

    @Test
    void shouldWrapUnsupportedResolverFailure() {
        final byte[] packet = packet((short) 1, new byte[]{(byte) 0x7f}, true);

        assertThatThrownBy(() -> IEXSegmentParser.parseMessages(
                packet, bytes -> {
                    throw new IllegalArgumentException("Unknown message type");
                }))
                .isInstanceOf(IEXMessageException.class)
                .hasMessageContaining("Unsupported or invalid message")
                .hasMessageContaining("Unknown message type");
    }

    private byte[] packet(final short messageCount, final byte[] message, final boolean completeLength) {
        final byte[] header = IEXMessageHeaderDataBuilder.messageHeader()
                .withMessageCount(messageCount)
                .getBytes();
        final int declaredLength = completeLength ? message.length : message.length + 1;
        final ByteBuffer buffer = ByteBuffer.allocate(IEXMessageHeader.LENGTH + 2 + message.length);
        buffer.put(header);
        buffer.put(IEXByteTestUtil.convert((short) declaredLength));
        buffer.put(message);
        return buffer.array();
    }

    private static final class TestMessage extends IEXMessage {
        private TestMessage(final IEXMessageType messageType) {
            super(messageType);
        }
    }
}
