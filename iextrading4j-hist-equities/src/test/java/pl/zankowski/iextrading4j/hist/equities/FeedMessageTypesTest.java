package pl.zankowski.iextrading4j.hist.equities;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.api.message.administrative.SystemEventMessage;
import pl.zankowski.iextrading4j.hist.api.message.auction.AuctionInformationMessage;
import pl.zankowski.iextrading4j.hist.api.message.trading.TradeMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.administrative.SecurityEventMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.trading.AddOrderMessage;
import pl.zankowski.iextrading4j.hist.equities.deep.trading.PriceLevelUpdateMessage;
import pl.zankowski.iextrading4j.hist.equities.tops.trading.QuoteUpdateMessage;

class FeedMessageTypesTest {

    @Test
    void sharedMessagesBelongToTheirSupportedFeeds() {
        assertThat(SystemEventMessage.class)
                .isAssignableTo(TopsMessage.class)
                .isAssignableTo(DeepMessage.class)
                .isAssignableTo(DeepPlusMessage.class);
        assertThat(TradeMessage.class)
                .isAssignableTo(TopsMessage.class)
                .isAssignableTo(DeepMessage.class)
                .isAssignableTo(DeepPlusMessage.class);
        assertThat(AuctionInformationMessage.class)
                .isAssignableTo(TopsMessage.class)
                .isAssignableTo(DeepMessage.class);
        assertThat(DeepPlusMessage.class.isAssignableFrom(AuctionInformationMessage.class))
                .isFalse();
        assertThat(SecurityEventMessage.class).isAssignableTo(DeepMessage.class).isAssignableTo(DeepPlusMessage.class);
        assertThat(TopsMessage.class.isAssignableFrom(SecurityEventMessage.class))
                .isFalse();
    }

    @Test
    void feedSpecificMessagesDoNotBelongToOtherFeeds() {
        assertThat(QuoteUpdateMessage.class).isAssignableTo(TopsMessage.class);
        assertThat(DeepMessage.class.isAssignableFrom(QuoteUpdateMessage.class)).isFalse();
        assertThat(DeepPlusMessage.class.isAssignableFrom(QuoteUpdateMessage.class))
                .isFalse();
        assertThat(PriceLevelUpdateMessage.class).isAssignableTo(DeepMessage.class);
        assertThat(TopsMessage.class.isAssignableFrom(PriceLevelUpdateMessage.class))
                .isFalse();
        assertThat(DeepPlusMessage.class.isAssignableFrom(PriceLevelUpdateMessage.class))
                .isFalse();
        assertThat(AddOrderMessage.class).isAssignableTo(DeepPlusMessage.class);
        assertThat(TopsMessage.class.isAssignableFrom(AddOrderMessage.class)).isFalse();
        assertThat(DeepMessage.class.isAssignableFrom(AddOrderMessage.class)).isFalse();
    }
}
