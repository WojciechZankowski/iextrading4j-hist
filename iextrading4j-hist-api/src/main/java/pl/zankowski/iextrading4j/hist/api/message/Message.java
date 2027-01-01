package pl.zankowski.iextrading4j.hist.api.message;

import java.io.Serializable;
import pl.zankowski.iextrading4j.hist.api.MessageTypeCode;

public interface Message extends Serializable {

    MessageTypeCode getMessageType();
}
