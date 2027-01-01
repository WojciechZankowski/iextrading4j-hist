package pl.zankowski.iextrading4j.hist.equities.tops;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.ByteBuffer;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.exception.MessageException;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.message.builder.MessageHeaderDataBuilder;
import pl.zankowski.iextrading4j.hist.api.message.trading.TradeMessage;
import pl.zankowski.iextrading4j.hist.api.message.trading.builder.TradeMessageDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;
import pl.zankowski.iextrading4j.hist.equities.tops.message.builder.QuoteUpdateMessageDataBuilder;
import pl.zankowski.iextrading4j.hist.equities.tops.trading.QuoteUpdateMessage;

class TopsMessageBlockTest {

    @Test
    void shouldSuccessfullyCreateMessageBlockInstance() {
        final MessageHeaderDataBuilder messageHeaderBuilder =
                MessageHeaderDataBuilder.messageHeader().withMessageCount((short) 2);
        final TradeMessageDataBuilder tradeMessageBuilder = TradeMessageDataBuilder.tradeMessage();
        final QuoteUpdateMessageDataBuilder quoteUpdateMessageBuilder = QuoteUpdateMessageDataBuilder.quoteMessage();

        final byte[] bytes = prepareMessages(messageHeaderBuilder, tradeMessageBuilder, quoteUpdateMessageBuilder);
        final TopsMessageBlock segment = TopsMessageBlock.createIEXSegment(bytes);
        final TopsMessage message = segment.getMessages().get(0);

        assertThat(segment.getMessages()).hasSize(2);
        assertThat(segment.getMessageHeader()).isEqualTo(messageHeaderBuilder.build());
        assertThat(message).isEqualTo(tradeMessageBuilder.build());
        assertThat(segment.getMessages().get(1)).isEqualTo(quoteUpdateMessageBuilder.build());
    }

    private byte[] prepareMessages(
            MessageHeaderDataBuilder iexMessageHeaderDataBuilder,
            TradeMessageDataBuilder iexTradeMessageDataBuilder,
            QuoteUpdateMessageDataBuilder iexQuoteUpdateMessageDataBuilder) {
        final ByteBuffer byteBuffer = ByteBuffer.allocate(124);
        byteBuffer.put(iexMessageHeaderDataBuilder.getBytes());
        byteBuffer.put(ByteTestUtil.convert((short) TradeMessage.TOPS16_LENGTH));
        byteBuffer.put(iexTradeMessageDataBuilder.getBytes());
        byteBuffer.put(ByteTestUtil.convert((short) QuoteUpdateMessage.LENGTH));
        byteBuffer.put(iexQuoteUpdateMessageDataBuilder.getBytes());
        return byteBuffer.array();
    }

    @Test
    void shouldRejectNullPacket() {
        assertThatThrownBy(() -> TopsMessageBlock.createIEXSegment(null))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("Packet is null");
    }

    @Test
    void shouldRejectTruncatedHeader() {
        assertThatThrownBy(() -> TopsMessageBlock.createIEXSegment(new byte[39]))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("Header requires 40 bytes");
    }

    @Test
    void shouldRejectTruncatedMessageLength() {
        final MessageHeaderDataBuilder header =
                MessageHeaderDataBuilder.messageHeader().withMessageCount((short) 1);
        final byte[] packet = header.getBytes();

        assertThatThrownBy(() -> TopsMessageBlock.createIEXSegment(packet))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("Truncated message length");
    }

    @Test
    void shouldRejectTruncatedMessageBody() {
        final MessageHeaderDataBuilder header =
                MessageHeaderDataBuilder.messageHeader().withMessageCount((short) 1);
        final byte[] packet = new byte[43];
        System.arraycopy(header.getBytes(), 0, packet, 0, 40);
        packet[40] = 0x04;
        packet[41] = 0x00;

        assertThatThrownBy(() -> TopsMessageBlock.createIEXSegment(packet))
                .isInstanceOf(MessageException.class)
                .hasMessageContaining("Truncated message");
    }
}
