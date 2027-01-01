package pl.zankowski.iextrading4j.hist.test.message;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.auction.AuctionInformationMessage;
import pl.zankowski.iextrading4j.hist.api.message.auction.field.Side;
import pl.zankowski.iextrading4j.hist.test.ExtendedUnitTestBase;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.auction.AuctionInformationMessage.createIEXMessage;

class AuctionInformationMessageTest extends ExtendedUnitTestBase {

    @Test
    void testIEXAuctionInformationMessage() throws IOException {
        final byte[] packet = loadPacket("AuctionInformationMessage.dump");

        final AuctionInformationMessage message = createIEXMessage(packet);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.AUCTION_INFORMATION);
        assertThat(message.getTimestamp()).isEqualTo(1509799500155613925L);
        assertThat(message.getSymbol()).isEqualTo("ZXIET");
        assertThat(message.getPairedShares()).isZero();
        assertThat(message.getReferencePrice()).isEqualTo(new Price(1000000));
        assertThat(message.getIndicativeClearingPrice()).isEqualTo(new Price(1000000));
        assertThat(message.getImbalanceShares()).isZero();
        assertThat(message.getSide()).isEqualTo(Side.NO_IMBALANCE);
        assertThat(message.getExtensionNumber()).isEqualTo((byte) 0);
        assertThat(message.getEventTime()).isEqualTo(1509799800);
        assertThat(message.getAuctionBookClearingPrice()).isEqualTo(new Price(1000000));
        assertThat(message.getCollarReferencePrice()).isEqualTo(new Price(0));
        assertThat(message.getLowerAuctionCollar()).isEqualTo(new Price(0));
        assertThat(message.getUpperAuctionCollar()).isEqualTo(new Price(0));
    }

}
