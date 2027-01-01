package pl.zankowski.iextrading4j.hist.api.message.administrative;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.administrative.builder.SecurityDirectoryMessageDataBuilder.defaultDirectoryMessage;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.LULDTier;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

class SecurityDirectoryMessageTest {

    @Test
    void constructor() {
        final byte securityDirectoryFlag = (byte) -64;
        final long timestamp = 1494855059287436131L;
        final String symbol = "SNAP";
        final int roundLotSize = 10;
        final Price adjustedPOCPrice = new Price(1234L);
        final LULDTier luldTier = LULDTier.TIER_1_NMS;

        final byte[] bytes = ByteTestUtil.prepareBytes(
                SecurityDirectoryMessage.LENGTH,
                CommonMessageType.SECURITY_DIRECTORY,
                securityDirectoryFlag,
                timestamp,
                symbol,
                roundLotSize,
                adjustedPOCPrice,
                luldTier);
        final SecurityDirectoryMessage message = SecurityDirectoryMessage.createIEXMessage(bytes);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.SECURITY_DIRECTORY);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
        assertThat(message.getSymbol()).isEqualTo(symbol);
        assertThat(message.getRoundLotSize()).isEqualTo(roundLotSize);
        assertThat(message.getAdjustedPOCPrice()).isEqualTo(adjustedPOCPrice);
        assertThat(message.getLuldTier()).isEqualTo(luldTier);
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(SecurityDirectoryMessage.class).usingGetClass().verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultDirectoryMessage()).verify();
    }
}
