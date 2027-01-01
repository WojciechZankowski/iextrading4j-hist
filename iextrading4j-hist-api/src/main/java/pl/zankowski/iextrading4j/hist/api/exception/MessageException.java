package pl.zankowski.iextrading4j.hist.api.exception;

import pl.zankowski.iextrading4j.hist.api.message.Message;

public class MessageException extends RuntimeException {

    public MessageException(final String message) {
        super(message);
    }

    public MessageException(final Class<? extends Message> clazz, final int length) {
        super("Failed to parse message. " + clazz.getSimpleName() + " requires " + length + " bytes.");
    }
}
