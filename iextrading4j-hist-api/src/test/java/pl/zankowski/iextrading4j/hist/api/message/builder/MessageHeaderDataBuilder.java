package pl.zankowski.iextrading4j.hist.api.message.builder;

import pl.zankowski.iextrading4j.hist.api.message.MessageHeader;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

public class MessageHeaderDataBuilder implements TestDataBuilder {

    private byte version = 1;
    private byte reserved = 1;
    private short messageProtocolID = -32766;
    private int channelID = 1;
    private int sessionID = 1133838336;
    private short payloadLength = 44;
    private short messageCount = 1;
    private long streamOffset = 5076984;
    private long firstMessageSequenceNumber = 115387;
    private long sendTime = 1494855059287436131L;

    public static MessageHeader defaultMessageHeader() {
        return messageHeader().build();
    }

    public static MessageHeaderDataBuilder messageHeader() {
        return new MessageHeaderDataBuilder();
    }

    public MessageHeaderDataBuilder withMessageCount(final short messageCount) {
        this.messageCount = messageCount;
        return this;
    }

    public MessageHeaderDataBuilder withVersion(final byte version) {
        this.version = version;
        return this;
    }

    public MessageHeaderDataBuilder withReserved(final byte reserved) {
        this.reserved = reserved;
        return this;
    }

    public MessageHeaderDataBuilder withMessageProtocolID(final short messageProtocolID) {
        this.messageProtocolID = messageProtocolID;
        return this;
    }

    public MessageHeaderDataBuilder withChannelID(final int channelID) {
        this.channelID = channelID;
        return this;
    }

    public MessageHeaderDataBuilder withSessionID(final int sessionID) {
        this.sessionID = sessionID;
        return this;
    }

    public MessageHeaderDataBuilder withPayloadLength(final short payloadLength) {
        this.payloadLength = payloadLength;
        return this;
    }

    public MessageHeaderDataBuilder withStreamOffset(final long streamOffset) {
        this.streamOffset = streamOffset;
        return this;
    }

    public MessageHeaderDataBuilder withFirstMessageSequenceNumber(final long firstMessageSequenceNumber) {
        this.firstMessageSequenceNumber = firstMessageSequenceNumber;
        return this;
    }

    public MessageHeaderDataBuilder withSendTime(final long sendTime) {
        this.sendTime = sendTime;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                MessageHeader.LENGTH,
                version,
                reserved,
                messageProtocolID,
                channelID,
                sessionID,
                payloadLength,
                messageCount,
                streamOffset,
                firstMessageSequenceNumber,
                sendTime);
    }

    public MessageHeader build() {
        return MessageHeader.createIEXMessageHeader(getBytes());
    }
}
