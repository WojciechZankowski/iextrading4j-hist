package pl.zankowski.iextrading4j.hist.test.segment;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.MessageHeader;
import pl.zankowski.iextrading4j.hist.api.message.MessageProtocol;
import pl.zankowski.iextrading4j.hist.api.message.trading.TradeMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.DeepMessageBlock;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class DeepSegmentTest extends ExtendedUnitTestBase {

    @Test
    void testDeepSegment() throws IOException {
        final byte[] packet = loadPacket("DEEPSegment.dump");

        final DeepMessageBlock segment = DeepMessageBlock.createIEXSegment(packet);

        final MessageHeader messageHeader = segment.getMessageHeader();
        assertThat(messageHeader.getVersion()).isEqualTo((byte) 1);
        assertThat(messageHeader.getMessageProtocolID()).isEqualTo(MessageProtocol.DEEP);
        assertThat(messageHeader.getChannelID()).isEqualTo(1);
        assertThat(messageHeader.getSessionID()).isEqualTo(1145176064);
        assertThat(messageHeader.getPayloadLength()).isEqualTo((short) 40);
        assertThat(messageHeader.getMessageCount()).isEqualTo((short) 1);
        assertThat(messageHeader.getStreamOffset()).isEqualTo(578248);
        assertThat(messageHeader.getFirstMessageSequenceNumber()).isEqualTo(25846);
        assertThat(messageHeader.getSendTime()).isEqualTo(1509799811104335442L);

        final List<DeepMessage> messages = segment.getMessages();
        final TradeMessage message = (TradeMessage) messages.get(0);
        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.TRADE_REPORT);
        assertThat(message.getTimestamp()).isEqualTo(1509799811101738406L);
        assertThat(message.getSymbol()).isEqualTo("ZXIET");
        assertThat(message.getSize()).isEqualTo(471);
        assertThat(message.getPrice()).isEqualTo(new Price(999500L));
        assertThat(message.getTradeID()).isEqualTo(3914566);
    }

}
