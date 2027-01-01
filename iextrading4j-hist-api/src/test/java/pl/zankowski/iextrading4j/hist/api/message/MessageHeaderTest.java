package pl.zankowski.iextrading4j.hist.api.message;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.builder.MessageHeaderDataBuilder.defaultMessageHeader;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

class MessageHeaderTest {

    @Test
    void shouldSuccessfullyCreateMessageHeader() {
        final byte version = 1;
        final byte reserved = 1;
        final MessageProtocol messageProtocolId = MessageProtocol.TOPS_1_5;
        final int channelID = 1;
        final int sessionID = 1133838336;
        final short payloadLength = 44;
        final short messageCount = 1;
        final long streamOffset = 5076984;
        final long firstMessageSequenceNumber = 115387;
        final long sendTime = 1494855059287436131L;

        final byte[] messageProtocolBytes = ByteTestUtil.convertUnsignedShort(messageProtocolId.getCode());
        final byte[] data = ByteTestUtil.prepareBytes(
                MessageHeader.LENGTH,
                version,
                reserved,
                messageProtocolBytes,
                channelID,
                sessionID,
                payloadLength,
                messageCount,
                streamOffset,
                firstMessageSequenceNumber,
                sendTime);
        final MessageHeader iexMessageHeader = MessageHeader.createIEXMessageHeader(data);

        assertThat(iexMessageHeader)
                .extracting(
                        MessageHeader::getVersion,
                        MessageHeader::getMessageProtocolID,
                        MessageHeader::getChannelID,
                        MessageHeader::getSessionID,
                        MessageHeader::getPayloadLength,
                        MessageHeader::getMessageCount,
                        MessageHeader::getStreamOffset,
                        MessageHeader::getFirstMessageSequenceNumber,
                        MessageHeader::getSendTime)
                .containsExactly(
                        version,
                        messageProtocolId,
                        channelID,
                        sessionID,
                        payloadLength,
                        messageCount,
                        streamOffset,
                        firstMessageSequenceNumber,
                        sendTime);
    }

    @Test
    void shouldTwoInstancesWithSameValuesBeEqual() {
        final MessageHeader firstMessageHeader = defaultMessageHeader();
        final MessageHeader secondMessageHeader = defaultMessageHeader();

        assertThat(firstMessageHeader).isEqualTo(secondMessageHeader);
        assertThat(firstMessageHeader).hasSameHashCodeAs(secondMessageHeader);
    }
}
