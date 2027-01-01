package pl.zankowski.iextrading4j.hist.api.message;

import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;

import java.io.Serializable;

public interface Message extends Serializable {

    MessageTypeCode getMessageType();
}
