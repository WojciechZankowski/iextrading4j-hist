package pl.zankowski.iextrading4j.hist.equities.snap;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.util.ByteConverter;
import pl.zankowski.iextrading4j.hist.api.util.ByteTestUtil;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

class EquitySnapshotMessageTest {

    @Test
    void shouldParseSnapshotRequestAndEndMessages() {
        final byte[] request = new byte[59];
        System.arraycopy(ByteTestUtil.convertUnsignedShort(57), 0, request, 0, 2);
        request[2] = (byte) 0x72;
        System.arraycopy(ByteConverter.convertToRightPaddedString("TOKEN", 40), 0,
                request, 3, 40);
        System.arraycopy(ByteConverter.toByteArray(1), 0, request, 43, 4);
        System.arraycopy(ByteConverter.toByteArray(123), 0, request, 47, 4);
        System.arraycopy(longBytes(456), 0, request, 51, 8);

        final SnapshotRequestMessage parsedRequest =
                SnapshotRequestMessage.create(request);

        assertThat(parsedRequest.getChannelId()).isEqualTo(1);
        assertThat(parsedRequest.getSessionId()).isEqualTo(123);
        assertThat(parsedRequest.getMinimumSequenceNumber()).isEqualTo(456L);
        assertThat(parsedRequest.getAuthenticationToken()).isEqualTo("TOKEN");

        final byte[] end = new byte[11];
        System.arraycopy(ByteTestUtil.convertUnsignedShort(9), 0, end, 0, 2);
        end[2] = (byte) 0x78;
        System.arraycopy(longBytes(789), 0, end, 3, 8);

        final SnapshotEndMessage parsedEnd = SnapshotEndMessage.create(end);

        assertThat(parsedEnd.getSnapshotSequenceNumber()).isEqualTo(789L);
    }

    @Test
    void shouldParseSnapshotDataTransportHeader() {
        final byte[] header = ByteTestUtil.prepareBytes(
                40,
                (byte) 1,
                (byte) 0,
                ByteTestUtil.convertUnsignedShort(0x8003),
                1,
                123,
                (short) 35,
                (short) 1,
                5076984L,
                115387L,
                1494855059287436131L);
        final byte[] data = new byte[45 + header.length];
        System.arraycopy(ByteTestUtil.convertUnsignedShort(data.length - 2), 0, data, 0, 2);
        data[2] = (byte) 0x64;
        System.arraycopy(header, 0, data, 3, header.length);
        System.arraycopy(ByteTestUtil.convertUnsignedShort(0), 0, data, 43, 2);

        final SnapshotDataMessage parsed = SnapshotDataMessage.create(data);

        assertThat(parsed.getIexTransportHeader().getMessageProtocolID())
                .isEqualTo(pl.zankowski.iextrading4j.hist.api.message.MessageProtocol.TOPS_1_6);
        assertThat(parsed.getIexMessageBlockLength()).isZero();
        assertThat(parsed.getIexMessageData()).isEmpty();
    }

    private static byte[] longBytes(final long value) {
        return new byte[]{
                (byte) value, (byte) (value >>> 8), (byte) (value >>> 16),
                (byte) (value >>> 24), (byte) (value >>> 32), (byte) (value >>> 40),
                (byte) (value >>> 48), (byte) (value >>> 56)};
    }
}
