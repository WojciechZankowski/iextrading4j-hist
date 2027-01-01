package pl.zankowski.iextrading4j.hist.api.message;

import org.junit.jupiter.api.Test;

import java.util.List;

import static java.util.Arrays.asList;
import static org.assertj.core.api.Assertions.assertThat;
import static pl.zankowski.iextrading4j.hist.api.message.builder.MessageHeaderDataBuilder.defaultMessageHeader;
import static pl.zankowski.iextrading4j.hist.api.message.trading.builder.TradeMessageDataBuilder.defaultTradeMessage;

class SegmentTest {

    @Test
    void shouldSuccessfullyCreateSegmentInstance() {
        final MessageHeader iexMessageHeader = defaultMessageHeader();
        final List<Message> iexMessageList = asList(defaultTradeMessage(), defaultTradeMessage());

        final Segment<Message> iexSegment = new TestIEXSegment(iexMessageHeader, iexMessageList);

        assertThat(iexSegment.getMessageHeader()).isEqualTo(iexMessageHeader);
        assertThat(iexSegment.getMessages()).isEqualTo(iexMessageList);
    }

    @Test
    void shouldTwoInstancesWithSameValuesBeEqual() {
        final MessageHeader iexMessageHeader = defaultMessageHeader();
        final List<Message> iexMessageList = asList(defaultTradeMessage(), defaultTradeMessage());

        final Segment<Message> firstSegment = new TestIEXSegment(iexMessageHeader, iexMessageList);
        final Segment<Message> secondSegment = new TestIEXSegment(iexMessageHeader, iexMessageList);

        assertThat(firstSegment).isEqualTo(secondSegment);
        assertThat(firstSegment).hasSameHashCodeAs(secondSegment);
    }

    private class TestIEXSegment extends Segment<Message> {

        public TestIEXSegment(MessageHeader messageHeader, List<Message> messages) {
            super(messageHeader, messages);
        }

    }

}
