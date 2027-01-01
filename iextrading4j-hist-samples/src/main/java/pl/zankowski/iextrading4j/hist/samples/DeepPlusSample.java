package pl.zankowski.iextrading4j.hist.samples;

import org.pcap4j.core.NotOpenException;
import org.pcap4j.core.PacketListener;
import org.pcap4j.core.PcapHandle;
import org.pcap4j.core.PcapNativeException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.DeepPlusMessageBlock;

/**
 * Sample runner for DEEP+ message segments. To be used with DPLS and DPLC captures.
 * DPLS - single-channel DEEP+ capture,
 * DPLC - channelized DEEP+ capture.
 */
public class DeepPlusSample {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeepPlusSample.class);

    public static void main(final String[] args)
            throws PcapNativeException, InterruptedException, NotOpenException, java.io.IOException {
        if (args.length != 1) {
            throw new IllegalArgumentException("Usage: DeepPlusSample <pcap-file>");
        }
        new DeepPlusSample().readDeepPlusSample(args[0]);
    }

    public void readDeepPlusSample(final String pcapPath)
            throws PcapNativeException, InterruptedException, NotOpenException, java.io.IOException {
        try (PcapCaptureSupport.PcapCapture capture = PcapCaptureSupport.open(pcapPath)) {
            final PcapHandle handle = capture.getHandle();
            final PacketListener listener = packet -> {
                final byte[] data = PcapCaptureSupport.getTransportPayload(packet);
                final DeepPlusMessageBlock block = DeepPlusMessageBlock.createIEXSegment(data);
                LOGGER.info("{}", block);
            };
            handle.loop(-1, listener);
        }
    }
}
