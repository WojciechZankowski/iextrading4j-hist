package pl.zankowski.iextrading4j.hist.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CommonMessageTypeTest {

    @Test
    void shouldResolveCommonTradeType() {
        assertThat(CommonMessageType.getMessageType((byte) 0x54)).isEqualTo(CommonMessageType.TRADE_REPORT);
    }

    @Test
    void shouldRejectUnknownCommonType() {
        assertThrows(IllegalArgumentException.class, () -> CommonMessageType.getMessageType((byte) 0x11));
    }
}
