package pl.zankowski.iextrading4j.hist.equities.deep.plus;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.message.MessageProtocol;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.trading.AddOrderMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.trading.field.DeepPlusSide;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

class DeepPlusMessageBlockTest {

    @Test
    void shouldParseAddOrderSegment() {
        final Price price = new Price(990500L);
        final byte[] addOrder = ByteTestUtil.prepareBytes(
                AddOrderMessage.LENGTH,
                DeepPlusMessageType.ADD_ORDER,
                DeepPlusSide.BUY,
                1494855059287436131L,
                "SNAP",
                429974L,
                100,
                price);
        final byte[] header = ByteTestUtil.prepareBytes(
                40,
                (byte) 1,
                (byte) 0,
                ByteTestUtil.convertUnsignedShort(0x8005),
                1,
                1133838336,
                (short) 40,
                (short) 1,
                5076984L,
                115387L,
                1494855059287436131L);
        final byte[] packet = Arrays.copyOf(header, header.length + 2 + addOrder.length);
        System.arraycopy(ByteTestUtil.convertUnsignedShort(addOrder.length), 0,
                packet, header.length, 2);
        System.arraycopy(addOrder, 0, packet, header.length + 2, addOrder.length);

        final DeepPlusMessageBlock segment =
                DeepPlusMessageBlock.createIEXSegment(packet);

        assertThat(segment.getMessageHeader().getMessageProtocolID())
                .isEqualTo(MessageProtocol.DEEP_PLUS);
        assertThat(segment.getMessages()).hasSize(1);
        final DeepPlusMessage message = segment.getMessages().get(0);
        assertThat(message).isInstanceOf(AddOrderMessage.class);
        assertThat(((AddOrderMessage) message).getOrderId()).isEqualTo(429974L);
    }
}
