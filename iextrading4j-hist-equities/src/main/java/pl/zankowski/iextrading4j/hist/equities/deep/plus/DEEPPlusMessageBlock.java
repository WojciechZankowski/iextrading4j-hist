package pl.zankowski.iextrading4j.hist.equities.deep.plus;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.message.MessageHeader;
import pl.zankowski.iextrading4j.hist.api.message.Segment;
import pl.zankowski.iextrading4j.hist.api.message.SegmentParser;
import pl.zankowski.iextrading4j.hist.api.message.administrative.OperationalHaltStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.RetailLiquidityIndicatorMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.SecurityDirectoryMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.ShortSalePriceTestStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.SystemEventMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.TradingStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.trading.TradeMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.administrative.SecurityEventMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.trading.AddOrderMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.trading.ClearBookMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.trading.OrderDeleteMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.trading.OrderExecutedMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.trading.OrderModifyMessage;

import java.util.List;

public class DeepPlusMessageBlock extends Segment<DeepPlusMessage> {

    private DeepPlusMessageBlock(final MessageHeader messageHeader,
                                    final List<DeepPlusMessage> messages) {
        super(messageHeader, messages);
    }

    public static DeepPlusMessageBlock createIEXSegment(final byte[] packet) {
        final MessageHeader header = SegmentParser.parseHeader(packet);
        final List<DeepPlusMessage> messages =
                SegmentParser.parseMessages(packet, DeepPlusMessageBlock::resolveMessage);
        return new DeepPlusMessageBlock(header, messages);
    }

    private static DeepPlusMessage resolveMessage(final byte[] bytes) {
        switch (bytes[0]) {
            case (byte) 0x53:
                return SystemEventMessage.createIEXMessage(bytes);
            case (byte) 0x44:
                return SecurityDirectoryMessage.createIEXMessage(bytes);
            case (byte) 0x48:
                return TradingStatusMessage.createIEXMessage(bytes);
            case (byte) 0x49:
                return RetailLiquidityIndicatorMessage.createIEXMessage(bytes);
            case (byte) 0x4f:
                return OperationalHaltStatusMessage.createIEXMessage(bytes);
            case (byte) 0x50:
                return ShortSalePriceTestStatusMessage.createIEXMessage(bytes);
            case (byte) 0x45:
                return SecurityEventMessage.createIEXMessage(bytes);
            case (byte) 0x61:
                return AddOrderMessage.createIEXMessage(bytes);
            case (byte) 0x4d:
                return OrderModifyMessage.createIEXMessage(bytes);
            case (byte) 0x52:
                return OrderDeleteMessage.createIEXMessage(bytes);
            case (byte) 0x4c:
                return OrderExecutedMessage.createIEXMessage(bytes);
            case (byte) 0x43:
                return ClearBookMessage.createIEXMessage(bytes);
            case (byte) 0x54:
                return TradeMessage.createIEXMessage(CommonMessageType.TRADE_REPORT, bytes);
            case (byte) 0x42:
                return TradeMessage.createIEXMessage(CommonMessageType.TRADE_BREAK, bytes);
            default:
                throw new IllegalArgumentException(
                        "Failed to create IEX Message. Message type not supported: "
                                + String.format("0x%02X", bytes[0]));
        }
    }
}
