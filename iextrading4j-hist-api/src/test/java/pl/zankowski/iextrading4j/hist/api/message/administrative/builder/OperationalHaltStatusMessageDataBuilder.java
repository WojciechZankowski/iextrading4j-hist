package pl.zankowski.iextrading4j.hist.api.message.administrative.builder;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.OperationalHaltStatusMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.OperationalHaltStatus;
import pl.zankowski.iextrading4j.hist.api.message.builder.TestDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

public class OperationalHaltStatusMessageDataBuilder implements TestDataBuilder {

    private OperationalHaltStatus status = OperationalHaltStatus.NOT_OPERATIONAL_HALTED;
    private long timestamp = 1494855059287436131L;
    private String symbol = "SNAP";

    public static OperationalHaltStatusMessage defaultHaltStatusMessage() {
        return haltStatusMessage().build();
    }

    public static OperationalHaltStatusMessageDataBuilder haltStatusMessage() {
        return new OperationalHaltStatusMessageDataBuilder();
    }

    public OperationalHaltStatusMessageDataBuilder withStatus(final OperationalHaltStatus status) {
        this.status = status;
        return this;
    }

    public OperationalHaltStatusMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public OperationalHaltStatusMessageDataBuilder withSymbol(final String symbol) {
        this.symbol = symbol;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                OperationalHaltStatusMessage.LENGTH,
                CommonMessageType.OPERATIONAL_HALT_STATUS,
                status,
                timestamp,
                symbol);
    }

    public OperationalHaltStatusMessage build() {
        return OperationalHaltStatusMessage.createIEXMessage(getBytes());
    }
}
