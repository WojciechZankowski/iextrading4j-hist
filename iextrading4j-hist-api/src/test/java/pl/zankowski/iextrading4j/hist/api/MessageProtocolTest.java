package pl.zankowski.iextrading4j.hist.api;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.message.MessageProtocol;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MessageProtocolTest {

    @Test
    void shouldResolveDeepPlusProtocol() {
        assertThat(MessageProtocol.getMessageProtocol(0x8005))
                .isEqualTo(MessageProtocol.DEEP_PLUS);
    }

    @Test
    void shouldSuccessfullyFindEnumBasedOnCode() {
        final MessageProtocol value = MessageProtocol.TOPS_1_6;

        final MessageProtocol result = MessageProtocol.getMessageProtocol(value.getCode());

        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowAnExceptionForUnknownCode() {
        assertThrows(IllegalArgumentException.class, () -> MessageProtocol.getMessageProtocol((byte) 0x11));
    }

}
