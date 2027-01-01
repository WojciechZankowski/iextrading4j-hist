package pl.zankowski.iextrading4j.hist.equities.deep.plus.trading;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.DeepPlusMessageType;

class DeepPlusMessageToStringTest {

    @Test
    void clearBookIncludesAllFields() {
        final byte[] bytes = ByteTestUtil.prepareBytes(
                ClearBookMessage.LENGTH, DeepPlusMessageType.CLEAR_BOOK, (byte) 0, 123L, "SNAP");

        assertThat(ClearBookMessage.createIEXMessage(bytes).toString())
                .isEqualTo("ClearBookMessage{timestamp=123, symbol='SNAP'} Message{messageType=CLEAR_BOOK}");
    }

    @Test
    void orderDeleteIncludesAllFields() {
        final byte[] bytes = ByteTestUtil.prepareBytes(
                OrderDeleteMessage.LENGTH, DeepPlusMessageType.ORDER_DELETE, (byte) 0, 123L, "SNAP", 456L);

        assertThat(OrderDeleteMessage.createIEXMessage(bytes).toString())
                .isEqualTo(
                        "OrderDeleteMessage{timestamp=123, symbol='SNAP', orderId=456} Message{messageType=ORDER_DELETE}");
    }

    @Test
    void orderModifyIncludesAllFieldsAndUnsignedSize() {
        final byte[] bytes = ByteTestUtil.prepareBytes(
                OrderModifyMessage.LENGTH,
                DeepPlusMessageType.ORDER_MODIFY,
                (byte) 1,
                123L,
                "SNAP",
                456L,
                -1,
                new Price(990500L));

        assertThat(OrderModifyMessage.createIEXMessage(bytes).toString())
                .isEqualTo("OrderModifyMessage{modifyFlags=1, timestamp=123, symbol='SNAP', orderId=456, "
                        + "size=4294967295, price=99.0500} Message{messageType=ORDER_MODIFY}");
    }

    @Test
    void orderExecutedIncludesAllFieldsAndUnsignedSize() {
        final byte[] bytes = ByteTestUtil.prepareBytes(
                OrderExecutedMessage.LENGTH,
                DeepPlusMessageType.ORDER_EXECUTED,
                (byte) -64,
                123L,
                "SNAP",
                456L,
                -1,
                new Price(990500L),
                789L);

        assertThat(OrderExecutedMessage.createIEXMessage(bytes).toString())
                .isEqualTo("OrderExecutedMessage{saleConditionFlag=-64, timestamp=123, symbol='SNAP', orderId=456, "
                        + "size=4294967295, price=99.0500, tradeId=789} Message{messageType=ORDER_EXECUTED}");
    }
}
