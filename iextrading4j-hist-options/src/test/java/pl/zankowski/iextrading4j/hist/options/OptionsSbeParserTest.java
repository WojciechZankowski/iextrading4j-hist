package pl.zankowski.iextrading4j.hist.options;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.options.sbe.SbeHeader;
import pl.zankowski.iextrading4j.hist.options.tops.QuoteUpdateNoCustomerInterestMessage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

import static org.assertj.core.api.Assertions.assertThat;

class OptionsSbeParserTest {

    @Test
    void shouldParseOptionsTopsQuoteUpdate() {
        final byte[] bytes = new byte[53];
        final ByteBuffer buffer = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN);
        buffer.putShort((short) 45);
        buffer.putShort((short) 200);
        buffer.putShort((short) 10000);
        buffer.putShort((short) 0);
        buffer.position(8);
        buffer.putLong(1234L);
        buffer.putInt(77);
        buffer.putInt(10);
        buffer.putLong(1500000000L);
        buffer.putInt(20);
        buffer.putLong(1510000000L);
        buffer.put((byte) 0);

        final QuoteUpdateNoCustomerInterestMessage message =
                QuoteUpdateNoCustomerInterestMessage.create(bytes);

        assertThat(message.getInstrumentId()).isEqualTo(77);
        assertThat(message.getBidSize()).isEqualTo(10);
        assertThat(message.getStatus()).isEqualTo((byte) 0);
        assertThat(message.getHeader()).isEqualTo(
                new SbeHeader((short) 45, (short) 200, (short) 10000, (short) 0));
    }
}
