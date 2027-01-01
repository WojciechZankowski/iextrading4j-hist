package pl.zankowski.iextrading4j.hist.api.message.administrative;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.administrative.builder.ShortSalePriceTestStatusMessageDataBuilder.defaultShortSaleMessage;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.Detail;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.ShortSalePriceTestStatus;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

class ShortSalePriceTestStatusMessageTest {

    @Test
    void constructor() {
        final ShortSalePriceTestStatus shortSalePriceTestStatus = ShortSalePriceTestStatus.PRICE_TEST_IN_EFFECT;
        final long timestamp = 1494855059287436131L;
        final String symbol = "SNAP";
        final Detail detail = Detail.PRICE_TEST_RESTRICTION_DEACTIVATED;

        final byte[] bytes = ByteTestUtil.prepareBytes(
                ShortSalePriceTestStatusMessage.LENGTH,
                CommonMessageType.SHORT_SALE_PRICE_TEST_STATUS,
                shortSalePriceTestStatus,
                timestamp,
                symbol,
                detail);
        final ShortSalePriceTestStatusMessage message = ShortSalePriceTestStatusMessage.createIEXMessage(bytes);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.SHORT_SALE_PRICE_TEST_STATUS);
        assertThat(message.getShortSalePriceTestStatus()).isEqualTo(shortSalePriceTestStatus);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
        assertThat(message.getSymbol()).isEqualTo(symbol);
        assertThat(message.getDetail()).isEqualTo(detail);
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(ShortSalePriceTestStatusMessage.class)
                .usingGetClass()
                .verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultShortSaleMessage()).verify();
    }
}
