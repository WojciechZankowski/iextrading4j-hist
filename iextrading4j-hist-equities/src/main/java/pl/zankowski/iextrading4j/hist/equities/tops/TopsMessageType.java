package pl.zankowski.iextrading4j.hist.equities.tops;

import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;

public enum TopsMessageType implements MessageTypeCode {

    QUOTE_UPDATE((byte) 0x51);

    private final byte code;

    TopsMessageType(final byte code) {
        this.code = code;
    }

    public byte getCode() {
        return code;
    }
}
