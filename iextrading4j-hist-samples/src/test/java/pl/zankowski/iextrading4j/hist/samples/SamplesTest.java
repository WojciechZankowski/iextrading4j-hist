package pl.zankowski.iextrading4j.hist.samples;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SamplesTest {

    @Test
    void topsRequiresOneCapturePath() {
        IllegalArgumentException missing = assertThrows(IllegalArgumentException.class,
                () -> TOPSSample.main(new String[0]));
        assertEquals("Usage: TOPSSample <pcap-file>", missing.getMessage());
        assertThrows(IllegalArgumentException.class,
                () -> TOPSSample.main(new String[]{"first.pcap", "second.pcap"}));
    }

    @Test
    void deepRequiresOneCapturePath() {
        IllegalArgumentException missing = assertThrows(IllegalArgumentException.class,
                () -> DEEPSample.main(new String[0]));
        assertEquals("Usage: DEEPSample <pcap-file>", missing.getMessage());
        assertThrows(IllegalArgumentException.class,
                () -> DEEPSample.main(new String[]{"first.pcap", "second.pcap"}));
    }
}
