package pl.zankowski.iextrading4j.hist.test.segment;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.message.MessageHeader;
import pl.zankowski.iextrading4j.hist.api.message.MessageProtocol;
import pl.zankowski.iextrading4j.hist.api.message.trading.TradeMessage;
import pl.zankowski.iextrading4j.hist.equities.tops.TopsMessageBlock;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class Tops16SegmentTest extends ExtendedUnitTestBase {

    @Test
    void testTops16Segment() throws IOException {
        final byte[] packet = loadPacket("TOPS16Segment.dump");

        final TopsMessageBlock segment = (TopsMessageBlock) TopsMessageBlock.createIEXSegment(packet);

        final MessageHeader messageHeader = segment.getMessageHeader();
        assertThat(messageHeader.getVersion()).isEqualTo((byte) 1);
        assertThat(messageHeader.getMessageProtocolID()).isEqualTo(MessageProtocol.TOPS_1_6);
        assertThat(messageHeader.getChannelID()).isEqualTo(1);
        assertThat(messageHeader.getSessionID()).isEqualTo(1145176064);
        assertThat(messageHeader.getPayloadLength()).isEqualTo((short) 40);
        assertThat(messageHeader.getMessageCount()).isEqualTo((short) 1);
        assertThat(messageHeader.getStreamOffset()).isEqualTo(952260);
        assertThat(messageHeader.getFirstMessageSequenceNumber()).isEqualTo(34343);
        assertThat(messageHeader.getSendTime()).isEqualTo(1509799811104335442L);

        final List<TopsMessage> messages = segment.getMessages();
        final TradeMessage message = (TradeMessage) messages.get(0);
        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.TRADE_REPORT);
        assertThat(message.getTimestamp()).isEqualTo(1509799811101738406L);
        assertThat(message.getSymbol()).isEqualTo("ZXIET");
        assertThat(message.getSize()).isEqualTo(471);
        assertThat(message.getPrice()).isEqualTo(new Price(999500L));
        assertThat(message.getTradeID()).isEqualTo(3914566);
    }

}
