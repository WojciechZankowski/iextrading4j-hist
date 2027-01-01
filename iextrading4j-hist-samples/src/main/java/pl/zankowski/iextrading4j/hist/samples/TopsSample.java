package pl.zankowski.iextrading4j.hist.samples;

import org.pcap4j.core.NotOpenException;
import org.pcap4j.core.PacketListener;
import org.pcap4j.core.PcapHandle;
import org.pcap4j.core.PcapNativeException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.zankowski.iextrading4j.hist.equities.tops.TopsMessageBlock;

public class TopsSample {

    private static final Logger LOGGER = LoggerFactory.getLogger(TopsSample.class);

    public static void main(String[] args)
            throws PcapNativeException, InterruptedException, NotOpenException, java.io.IOException {
        if (args.length != 1) {
            throw new IllegalArgumentException("Usage: TopsSample <pcap-file>");
        }
        final TopsSample topsSample = new TopsSample();
        topsSample.readTopsSample(args[0]);
    }

    public void readTopsSample(final String pcapPath)
            throws PcapNativeException, InterruptedException, NotOpenException, java.io.IOException {
        try (PcapCaptureSupport.PcapCapture capture = PcapCaptureSupport.open(pcapPath)) {
            final PcapHandle handle = capture.getHandle();
            PacketListener packetListener = packet -> {
                final byte[] data = PcapCaptureSupport.getTransportPayload(packet);
                final TopsMessageBlock block = TopsMessageBlock.createIEXSegment(data);
                LOGGER.info("{}", block);
            };
            handle.loop(-1, packetListener);
        }
    }
}
