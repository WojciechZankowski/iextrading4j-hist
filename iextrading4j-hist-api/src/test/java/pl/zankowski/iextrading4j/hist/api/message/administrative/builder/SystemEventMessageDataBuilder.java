package pl.zankowski.iextrading4j.hist.api.message.administrative.builder;

import pl.zankowski.iextrading4j.hist.api.CommonMessageType;
import pl.zankowski.iextrading4j.hist.api.message.administrative.SystemEventMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.field.SystemEvent;
import pl.zankowski.iextrading4j.hist.api.message.builder.TestDataBuilder;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

public class SystemEventMessageDataBuilder implements TestDataBuilder {

    private SystemEvent systemEvent = SystemEvent.MESSAGES_START;
    private long timestamp = 1494855059287436131L;

    public static SystemEventMessage defaultSystemEventMessage() {
        return systemEventMessage().build();
    }

    public static SystemEventMessageDataBuilder systemEventMessage() {
        return new SystemEventMessageDataBuilder();
    }

    public SystemEventMessageDataBuilder withSystemEvent(final SystemEvent systemEvent) {
        this.systemEvent = systemEvent;
        return this;
    }

    public SystemEventMessageDataBuilder withTimestamp(final long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    @Override
    public byte[] getBytes() {
        return ByteTestUtil.prepareBytes(
                SystemEventMessage.LENGTH, CommonMessageType.SYSTEM_EVENT, systemEvent, timestamp);
    }

    public SystemEventMessage build() {
        return SystemEventMessage.createIEXMessage(getBytes());
    }
}
