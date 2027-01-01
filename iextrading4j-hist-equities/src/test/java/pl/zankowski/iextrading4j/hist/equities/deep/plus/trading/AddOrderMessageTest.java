package pl.zankowski.iextrading4j.hist.equities.deep.plus.trading;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.DeepPlusMessageType;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.trading.field.DeepPlusSide;

import static org.assertj.core.api.Assertions.assertThat;

class AddOrderMessageTest {

    @Test
    void shouldParseAddOrderMessage() {
        final long timestamp = 1494855059287436131L;
        final String symbol = "SNAP";
        final long orderId = 429974L;
        final int size = 100;
        final Price price = new Price(990500L);
        final byte[] bytes = ByteTestUtil.prepareBytes(
                AddOrderMessage.LENGTH,
                DeepPlusMessageType.ADD_ORDER,
                DeepPlusSide.BUY,
                timestamp,
                symbol,
                orderId,
                size,
                price);

        final AddOrderMessage message =
                AddOrderMessage.createIEXMessage(bytes);

        assertThat(message.getMessageType()).isEqualTo(DeepPlusMessageType.ADD_ORDER);
        assertThat(message.isBuy()).isTrue();
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
        assertThat(message.getSymbol()).isEqualTo(symbol);
        assertThat(message.getOrderId()).isEqualTo(orderId);
        assertThat(message.getSize()).isEqualTo(size);
        assertThat(message.getPrice()).isEqualTo(price);
    }
}
