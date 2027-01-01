package pl.zankowski.iextrading4j.hist.api.message.auction.builder;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.auction.AuctionInformationMessage;
import pl.zankowski.iextrading4j.hist.api.message.auction.field.AuctionType;
import pl.zankowski.iextrading4j.hist.api.message.auction.field.Side;
import pl.zankowski.iextrading4j.hist.api.message.builder.TestDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

public class AuctionInformationMessageDataBuilder implements TestDataBuilder {

    private AuctionType auctionType = AuctionType.HALT_AUCTION;
    private long timestamp = 1494855059287436131L;
    private String symbol = "SNAP";
    private int pairedShares = 2;
    private Price referencePrice = new Price(1234L);
    private Price indicativeClearingPrice = new Price(1234L);
    private int imbalanceShares = 5;
    private Side side = Side.NO_IMBALANCE;
    private byte extensionNumber = (byte) 1;
    private int eventTime = 1234;
    private Price auctionBookClearingPrice = new Price(1234L);
    private Price collarReferencePrice = new Price(1234L);
    private Price lowerAuctionCollar = new Price(1234L);
    private Price upperAuctionCollar = new Price(1234L);

    public static AuctionInformationMessage defaultAuctionMessage() {
        return auctionMessage().build();
    }

    public static AuctionInformationMessageDataBuilder auctionMessage() {
        return new AuctionInformationMessageDataBuilder();
    }

    public AuctionInformationMessageDataBuilder withAuctionType(final AuctionType auctionType) {
        this.auctionType = auctionType;
        return this;
    }

    public AuctionInformationMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public AuctionInformationMessageDataBuilder withSymbol(final String symbol) {
        this.symbol = symbol;
        return this;
    }

    public AuctionInformationMessageDataBuilder withPairedShares(final int pairedShares) {
        this.pairedShares = pairedShares;
        return this;
    }

    public AuctionInformationMessageDataBuilder withReferencePrice(final Price referencePrice) {
        this.referencePrice = referencePrice;
        return this;
    }

    public AuctionInformationMessageDataBuilder withIndicativeClearingPrice(final Price indicativeClearingPrice) {
        this.indicativeClearingPrice = indicativeClearingPrice;
        return this;
    }

    public AuctionInformationMessageDataBuilder withImbalanceShares(final int imbalanceShares) {
        this.imbalanceShares = imbalanceShares;
        return this;
    }

    public AuctionInformationMessageDataBuilder withSide(final Side side) {
        this.side = side;
        return this;
    }

    public AuctionInformationMessageDataBuilder withExtensionNumber(final byte extensionNumber) {
        this.extensionNumber = extensionNumber;
        return this;
    }

    public AuctionInformationMessageDataBuilder withEventTime(final int eventTime) {
        this.eventTime = eventTime;
        return this;
    }

    public AuctionInformationMessageDataBuilder withAuctionBookClearingPrice(final Price auctionBookClearingPrice) {
        this.auctionBookClearingPrice = auctionBookClearingPrice;
        return this;
    }

    public AuctionInformationMessageDataBuilder withCollarReferencePrice(final Price collarReferencePrice) {
        this.collarReferencePrice = collarReferencePrice;
        return this;
    }

    public AuctionInformationMessageDataBuilder withLowerAuctionCollar(final Price lowerAuctionCollar) {
        this.lowerAuctionCollar = lowerAuctionCollar;
        return this;
    }

    public AuctionInformationMessageDataBuilder withUpperAuctionCollar(final Price upperAuctionCollar) {
        this.upperAuctionCollar = upperAuctionCollar;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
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
    }

    public AuctionInformationMessage build() {
        return AuctionInformationMessage.createIEXMessage(getBytes());
    }
}
