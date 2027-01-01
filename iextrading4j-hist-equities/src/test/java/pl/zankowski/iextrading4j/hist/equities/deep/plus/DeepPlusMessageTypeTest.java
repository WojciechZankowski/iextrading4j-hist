package pl.zankowski.iextrading4j.hist.equities.deep.plus;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DeepPlusMessageTypeTest {

    @Test
    void shouldResolveAddOrderType() {
        assertThat(DeepPlusMessageType.getMessageType((byte) 0x61))
                .isEqualTo(DeepPlusMessageType.ADD_ORDER);
    }
}
