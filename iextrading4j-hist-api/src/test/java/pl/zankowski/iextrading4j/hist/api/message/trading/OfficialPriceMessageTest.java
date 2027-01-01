package pl.zankowski.iextrading4j.hist.api.message.trading;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.trading.builder.OfficialPriceMessageDataBuilder.defaultOfficialPriceMessage;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.trading.field.PriceType;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

class OfficialPriceMessageTest {

    @Test
    void constructor() {
        final PriceType priceType = PriceType._OFFICIAL_CLOSING_PRICE;
        final long timestamp = 1494855059287436131L;
        final String symbol = "SNAP";
        final Price officialPrice = new Price(1234L);

        final byte[] bytes = ByteTestUtil.prepareBytes(
                OfficialPriceMessage.LENGTH,
                CommonMessageType.OFFICIAL_PRICE_MESSAGE,
                priceType,
                timestamp,
                symbol,
                officialPrice);
        final OfficialPriceMessage message = OfficialPriceMessage.createIEXMessage(bytes);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.OFFICIAL_PRICE_MESSAGE);
        assertThat(message.getPriceType()).isEqualTo(priceType);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
        assertThat(message.getSymbol()).isEqualTo(symbol);
        assertThat(message.getOfficialPrice()).isEqualTo(officialPrice);
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(OfficialPriceMessage.class).usingGetClass().verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultOfficialPriceMessage()).verify();
    }
}
