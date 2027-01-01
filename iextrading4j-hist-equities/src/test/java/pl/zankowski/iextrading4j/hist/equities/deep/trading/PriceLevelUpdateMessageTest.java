package pl.zankowski.iextrading4j.hist.equities.deep.trading;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;
import pl.zankowski.iextrading4j.hist.equities.deep.DeepMessageType;
import pl.zankowski.iextrading4j.hist.equities.deep.trading.field.EventFlag;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.equities.deep.trading.builder.PriceLevelUpdateMessageDataBuilder.defaultPriceLevelMessage;

class PriceLevelUpdateMessageTest {

    @Test
    void constructor() {
        final MessageTypeCode messageType = DeepMessageType.PRICE_LEVEL_UPDATE_BUY;
        final EventFlag eventFlag = EventFlag.EVENT_PROCESSING_COMPLETE;
        final long timestamp = 1494855059287436131L;
        final String symbol = "SNAP";
        final int size = 12;
        final Price price = new Price(1234L);

        final byte[] bytes = ByteTestUtil.prepareBytes(PriceLevelUpdateMessage.LENGTH, messageType, eventFlag,
                timestamp, symbol, size, price);
        final PriceLevelUpdateMessage message = PriceLevelUpdateMessage.createIEXMessage(messageType, bytes);

        assertThat(message.getMessageType()).isEqualTo(messageType);
        assertThat(message.getEventFlag()).isEqualTo(eventFlag);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
        assertThat(message.getSymbol()).isEqualTo(symbol);
        assertThat(message.getSize()).isEqualTo(size);
        assertThat(message.getPrice()).isEqualTo(price);
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(PriceLevelUpdateMessage.class)
                .usingGetClass()
                .verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultPriceLevelMessage())
                .verify();
    }

}
