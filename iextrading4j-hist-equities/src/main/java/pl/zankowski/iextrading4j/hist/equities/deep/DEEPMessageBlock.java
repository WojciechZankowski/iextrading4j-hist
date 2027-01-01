package pl.zankowski.iextrading4j.hist.equities.deep;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.Message;
import pl.zankowski.iextrading4j.hist.api.message.MessageHeader;
import pl.zankowski.iextrading4j.hist.api.message.Segment;
import pl.zankowski.iextrading4j.hist.api.message.SegmentParser;
import pl.zankowski.iextrading4j.hist.api.message.administrative.OperationalHaltStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.RetailLiquidityIndicatorMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.SecurityDirectoryMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.ShortSalePriceTestStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.SystemEventMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.TradingStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.auction.AuctionInformationMessage;
import pl.zankowski.iextrading4j.hist.api.message.trading.OfficialPriceMessage;
import pl.zankowski.iextrading4j.hist.api.message.trading.TradeMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.administrative.SecurityEventMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.trading.PriceLevelUpdateMessage;

import java.util.List;

public class DEEPMessageBlock extends Segment {

    private DEEPMessageBlock(
            final MessageHeader messageHeader,
            final List<Message> messages) {
        super(messageHeader, messages);
    }

    public static DEEPMessageBlock createIEXSegment(final byte[] packet) {
        final MessageHeader iexMessageHeader = SegmentParser.parseHeader(packet);
        final List<Message> iexMessages = SegmentParser.parseMessages(packet, DEEPMessageBlock::resolveMessage);
        return new DEEPMessageBlock(iexMessageHeader, iexMessages);
    }


    private static Message resolveMessage(final byte[] bytes) {
        switch (bytes[0]) {
            case (byte) 0x54:
                return TradeMessage.createIEXMessage(CommonMessageType.TRADE_REPORT, bytes);
            case (byte) 0x42:
                return TradeMessage.createIEXMessage(CommonMessageType.TRADE_BREAK, bytes);
            case (byte) 0x53:
                return SystemEventMessage.createIEXMessage(bytes);
            case (byte) 0x44:
                return SecurityDirectoryMessage.createIEXMessage(bytes);
            case (byte) 0x48:
                return TradingStatusMessage.createIEXMessage(bytes);
            case (byte) 0x4f:
                return OperationalHaltStatusMessage.createIEXMessage(bytes);
            case (byte) 0x50:
                return ShortSalePriceTestStatusMessage.createIEXMessage(bytes);
            case (byte) 0x58:
                return OfficialPriceMessage.createIEXMessage(bytes);
            case (byte) 0x45:
                return SecurityEventMessage.createIEXMessage(bytes);
            case (byte) 0x38:
                return PriceLevelUpdateMessage.createIEXMessage(DeepMessageType.PRICE_LEVEL_UPDATE_BUY, bytes);
            case (byte) 0x35:
                return PriceLevelUpdateMessage.createIEXMessage(DeepMessageType.PRICE_LEVEL_UPDATE_SELL, bytes);
            case (byte) 0x41:
                return AuctionInformationMessage.createIEXMessage(bytes);
            case (byte) 0x49:
                return RetailLiquidityIndicatorMessage.createIEXMessage(bytes);
            default:
                throw new IllegalArgumentException(
                        "Failed to create IEX Message. Message type not supported: "
                                + String.format("0x%02X", bytes[0]));
        }
    }

}
