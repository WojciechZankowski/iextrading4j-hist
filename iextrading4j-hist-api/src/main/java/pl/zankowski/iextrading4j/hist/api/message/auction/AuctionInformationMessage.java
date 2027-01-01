package pl.zankowski.iextrading4j.hist.api.message.auction;

import static pl.zankowski.iextrading4j.hist.api.CommonMessageType.AUCTION_INFORMATION;

import java.util.Arrays;
import java.util.Objects;
import pl.zankowski.iextrading4j.hist.api.field.Price;
import pl.zankowski.iextrading4j.hist.api.message.AbstractMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.message.auction.field.AuctionType;
import pl.zankowski.iextrading4j.hist.api.message.auction.field.Side;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;

public class AuctionInformationMessage extends AbstractMessage implements TopsMessage, DeepMessage {

    public static final int LENGTH = 80;

    private final AuctionType auctionType;
    private final long timestamp;
    private final String symbol;
    private final int pairedShares;
    private final Price referencePrice;
    private final Price indicativeClearingPrice;
    private final int imbalanceShares;
    private final Side side;
    private final byte extensionNumber;
    private final int eventTime;
    private final Price auctionBookClearingPrice;
    private final Price collarReferencePrice;
    private final Price lowerAuctionCollar;
    private final Price upperAuctionCollar;

    private AuctionInformationMessage(
            final AuctionType auctionType,
            final long timestamp,
            final String symbol,
            final int pairedShares,
            final Price referencePrice,
            final Price indicativeClearingPrice,
            final int imbalanceShares,
            final Side side,
            final byte extensionNumber,
            final int eventTime,
            final Price auctionBookClearingPrice,
            final Price collarReferencePrice,
            final Price lowerAuctionCollar,
            final Price upperAuctionCollar) {
        super(AUCTION_INFORMATION);
        this.auctionType = auctionType;
        this.timestamp = timestamp;
        this.symbol = symbol;
        this.pairedShares = pairedShares;
        this.referencePrice = referencePrice;
        this.indicativeClearingPrice = indicativeClearingPrice;
        this.imbalanceShares = imbalanceShares;
        this.side = side;
        this.extensionNumber = extensionNumber;
        this.eventTime = eventTime;
        this.auctionBookClearingPrice = auctionBookClearingPrice;
        this.collarReferencePrice = collarReferencePrice;
        this.lowerAuctionCollar = lowerAuctionCollar;
        this.upperAuctionCollar = upperAuctionCollar;
    }

    public static AuctionInformationMessage createIEXMessage(final byte[] bytes) {
        final AuctionType auctionType = AuctionType.getAuctionType(bytes[1]);
        final long timestamp = ByteConverter.convertBytesToLong(Arrays.copyOfRange(bytes, 2, 10));
        final String symbol = ByteConverter.convertBytesToString(Arrays.copyOfRange(bytes, 10, 18));
        final int pairedShares = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 18, 22));
        final Price referencePrice = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 22, 30));
        final Price indicativeClearingPrice = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 30, 38));
        final int imbalanceShares = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 38, 42));
        final Side imbalanceSide = Side.getSide(bytes[42]);
        final byte extensionNumber = bytes[43];
        final int scheduledAuctionTime = ByteConverter.convertBytesToInt(Arrays.copyOfRange(bytes, 44, 48));
        final Price auctionBookClearingPrice = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 48, 56));
        final Price collarReferencePrice = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 56, 64));
        final Price lowerAuctionCollar = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 64, 72));
        final Price upperAuctionCollar = ByteConverter.convertBytesToIEXPrice(Arrays.copyOfRange(bytes, 72, 80));

        return new AuctionInformationMessage(
                auctionType,
                timestamp,
                symbol,
                pairedShares,
                referencePrice,
                indicativeClearingPrice,
                imbalanceShares,
                imbalanceSide,
                extensionNumber,
                scheduledAuctionTime,
                auctionBookClearingPrice,
                collarReferencePrice,
                lowerAuctionCollar,
                upperAuctionCollar);
    }

    public AuctionType getAuctionType() {
        return auctionType;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getPairedShares() {
        return pairedShares;
    }

    public Price getReferencePrice() {
        return referencePrice;
    }

    public Price getIndicativeClearingPrice() {
        return indicativeClearingPrice;
    }

    public int getImbalanceShares() {
        return imbalanceShares;
    }

    public Side getSide() {
        return side;
    }

    public byte getExtensionNumber() {
        return extensionNumber;
    }

    public int getEventTime() {
        return eventTime;
    }

    public Price getAuctionBookClearingPrice() {
        return auctionBookClearingPrice;
    }

    public Price getCollarReferencePrice() {
        return collarReferencePrice;
    }

    public Price getLowerAuctionCollar() {
        return lowerAuctionCollar;
    }

    public Price getUpperAuctionCollar() {
        return upperAuctionCollar;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        final AuctionInformationMessage that = (AuctionInformationMessage) o;
        return timestamp == that.timestamp
                && pairedShares == that.pairedShares
                && imbalanceShares == that.imbalanceShares
                && extensionNumber == that.extensionNumber
                && eventTime == that.eventTime
                && auctionType == that.auctionType
                && Objects.equals(symbol, that.symbol)
                && Objects.equals(referencePrice, that.referencePrice)
                && Objects.equals(indicativeClearingPrice, that.indicativeClearingPrice)
                && side == that.side
                && Objects.equals(auctionBookClearingPrice, that.auctionBookClearingPrice)
                && Objects.equals(collarReferencePrice, that.collarReferencePrice)
                && Objects.equals(lowerAuctionCollar, that.lowerAuctionCollar)
                && Objects.equals(upperAuctionCollar, that.upperAuctionCollar);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                super.hashCode(),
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

    @Override
    public String toString() {
        return "AuctionInformationMessage{" + "auctionType="
                + auctionType + ", timestamp="
                + timestamp + ", symbol='"
                + symbol + '\'' + ", pairedShares="
                + pairedShares + ", referencePrice="
                + referencePrice + ", indicativeClearingPrice="
                + indicativeClearingPrice + ", imbalanceShares="
                + imbalanceShares + ", side="
                + side + ", extensionNumber="
                + extensionNumber + ", eventTime="
                + eventTime + ", auctionBookClearingPrice="
                + auctionBookClearingPrice + ", collarReferencePrice="
                + collarReferencePrice + ", lowerAuctionCollar="
                + lowerAuctionCollar + ", upperAuctionCollar="
                + upperAuctionCollar + "} "
                + super.toString();
    }
}
