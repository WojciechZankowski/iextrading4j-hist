package pl.zankowski.iextrading4j.hist.equities.deep.administrative.builder;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.builder.TestDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;
import pl.zankowski.iextrading4j.hist.equities.deep.administrative.SecurityEventMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.administrative.field.SecurityEvent;

public class SecurityEventMessageDataBuilder implements TestDataBuilder {

    private SecurityEvent securityEvent = SecurityEvent.OPENING_PROCESS_COMPLETE;
    private long timestamp = 1494855059287436131L;
    private String symbol = "SNAP";

    public static SecurityEventMessage defaultSecurityEventMessage() {
        return securityEventMessage().build();
    }

    public static SecurityEventMessageDataBuilder securityEventMessage() {
        return new SecurityEventMessageDataBuilder();
    }

    public SecurityEventMessageDataBuilder withSecurityEvent(final SecurityEvent securityEvent) {
        this.securityEvent = securityEvent;
        return this;
    }

    public SecurityEventMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public SecurityEventMessageDataBuilder withSymbol(final String symbol) {
        this.symbol = symbol;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                SecurityEventMessage.LENGTH, CommonMessageType.SECURITY_EVENT, securityEvent, timestamp, symbol);
    }

    public SecurityEventMessage build() {
        return SecurityEventMessage.createIEXMessage(getBytes());
    }
}
