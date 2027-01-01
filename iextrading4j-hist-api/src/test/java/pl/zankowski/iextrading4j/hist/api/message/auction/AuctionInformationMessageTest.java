package pl.zankowski.iextrading4j.hist.api.message.auction;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.auction.builder.AuctionInformationMessageDataBuilder.defaultAuctionMessage;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.api.util.ToStringVerifier;
import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.auction.field.AuctionType;
import pl.zankowski.iextrading4j.hist.api.message.auction.field.Side;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

class AuctionInformationMessageTest {

    @Test
    void constructor() {
        final AuctionType auctionType = AuctionType.HALT_AUCTION;
        final long timestamp = 1494855059287436131L;
        final String symbol = "SNAP";
        final int pairedShares = 2;
        final Price referencePrice = new Price(1234L);
        final Price indicativeClearingPrice = new Price(1234L);
        final int imbalanceShares = 5;
        final Side side = Side.NO_IMBALANCE;
        final byte extensionNumber = (byte) 1;
        final int eventTime = 1234;
        final Price auctionBookClearingPrice = new Price(1234L);
        final Price collarReferencePrice = new Price(1234L);
        final Price lowerAuctionCollar = new Price(1234L);
        final Price upperAuctionCollar = new Price(1234L);

        final byte[] bytes = ByteTestUtil.prepareBytes(
                AuctionInformationMessage.LENGTH,
                CommonMessageType.AUCTION_INFORMATION,
                auctionType,
                timestamp,
                symbol,
                pairedShares,
                referencePrice,
                indicativeClearingPrice,
                imbalanceShares,
                side,
                extensionNumber,
                eventTime,
                auctionBookClearingPrice,
                collarReferencePrice,
                lowerAuctionCollar,
                upperAuctionCollar);
        final AuctionInformationMessage message = AuctionInformationMessage.createIEXMessage(bytes);

        assertThat(message.getMessageType()).isEqualTo(CommonMessageType.AUCTION_INFORMATION);
        assertThat(message.getAuctionType()).isEqualTo(auctionType);
        assertThat(message.getTimestamp()).isEqualTo(timestamp);
        assertThat(message.getSymbol()).isEqualTo(symbol);
        assertThat(message.getPairedShares()).isEqualTo(pairedShares);
        assertThat(message.getReferencePrice()).isEqualTo(referencePrice);
        assertThat(message.getIndicativeClearingPrice()).isEqualTo(indicativeClearingPrice);
        assertThat(message.getImbalanceShares()).isEqualTo(imbalanceShares);
        assertThat(message.getSide()).isEqualTo(side);
        assertThat(message.getExtensionNumber()).isEqualTo(extensionNumber);
        assertThat(message.getEventTime()).isEqualTo(eventTime);
        assertThat(message.getAuctionBookClearingPrice()).isEqualTo(auctionBookClearingPrice);
        assertThat(message.getCollarReferencePrice()).isEqualTo(collarReferencePrice);
        assertThat(message.getLowerAuctionCollar()).isEqualTo(lowerAuctionCollar);
        assertThat(message.getUpperAuctionCollar()).isEqualTo(upperAuctionCollar);
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(AuctionInformationMessage.class).usingGetClass().verify();
    }

    @Test
    void toStringVerification() {
        ToStringVerifier.forObject(defaultAuctionMessage()).verify();
    }
}
