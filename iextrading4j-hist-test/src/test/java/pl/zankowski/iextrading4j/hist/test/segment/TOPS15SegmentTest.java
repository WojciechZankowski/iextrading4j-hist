package pl.zankowski.iextrading4j.hist.test.segment;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.message.MessageHeader;
import pl.zankowski.iextrading4j.hist.api.message.MessageProtocol;
import pl.zankowski.iextrading4j.hist.equities.tops.TopsMessageBlock;
import pl.zankowski.iextrading4j.hist.equities.tops.TopsMessageType;
import pl.zankowski.iextrading4j.hist.equities.tops.trading.QuoteUpdateMessage;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class Tops15SegmentTest extends ExtendedUnitTestBase {

    @Test
    void testTops15Segment() throws IOException {
        final byte[] packet = loadPacket("TOPS15Segment.dump");

        final TopsMessageBlock segment = (TopsMessageBlock) TopsMessageBlock.createIEXSegment(packet);

        final MessageHeader messageHeader = segment.getMessageHeader();
        assertThat(messageHeader.getVersion()).isEqualTo((byte) 1);
        assertThat(messageHeader.getMessageProtocolID()).isEqualTo(MessageProtocol.TOPS_1_5);
        assertThat(messageHeader.getChannelID()).isEqualTo(1);
        assertThat(messageHeader.getSessionID()).isEqualTo(1144717312);
        assertThat(messageHeader.getPayloadLength()).isEqualTo((short) 44);
        assertThat(messageHeader.getMessageCount()).isEqualTo((short) 1);
        assertThat(messageHeader.getStreamOffset()).isEqualTo(371580);
        assertThat(messageHeader.getFirstMessageSequenceNumber()).isEqualTo(8446);
        assertThat(messageHeader.getSendTime()).isEqualTo(1509192000487009269L);

        final List<TopsMessage> messages = segment.getMessages();
        final QuoteUpdateMessage message = (QuoteUpdateMessage) messages.get(0);
        assertThat(message.getMessageType()).isEqualTo(TopsMessageType.QUOTE_UPDATE);
        assertThat(message.getTimestamp()).isEqualTo(1509192000475229769L);
        assertThat(message.getSymbol()).isEqualTo("ZIEXT");
        assertThat(message.getBidSize()).isZero();
        assertThat(message.getBidPrice()).isEqualTo(new Price(0));
        assertThat(message.getAskPrice()).isEqualTo(new Price(10000L));
        assertThat(message.getAskSize()).isEqualTo(100);
    }

}
