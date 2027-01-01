package pl.zankowski.iextrading4j.hist.samples;

import org.pcap4j.core.NotOpenException;
import org.pcap4j.core.PacketListener;
import org.pcap4j.core.PcapHandle;
import org.pcap4j.core.PcapNativeException;
import org.pcap4j.core.Pcaps;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.zankowski.iextrading4j.hist.api.message.IEXSegment;
import pl.zankowski.iextrading4j.hist.deep.IEXDEEPMessageBlock;

public class DEEPSample {

    private static final Logger LOGGER = LoggerFactory.getLogger(DEEPSample.class);

    public static void main(String[] args) throws PcapNativeException, InterruptedException, NotOpenException {
        if (args.length != 1) {
            throw new IllegalArgumentException("Usage: DEEPSample <pcap-file>");
        }
        final DEEPSample deepSample = new DEEPSample();
        deepSample.readDEEPsample(args[0]);
    }

    private void readDEEPsample(final String pcapPath) throws PcapNativeException, InterruptedException, NotOpenException {
        final PcapHandle handle = Pcaps.openOffline(pcapPath, PcapHandle.TimestampPrecision.MICRO);
        try {
            PacketListener packetListener = packet -> {
                final byte[] data = packet.getPayload().getPayload().getPayload().getRawData();
                final IEXSegment block = IEXDEEPMessageBlock.createIEXSegment(data);
                LOGGER.info("{}", block);
            };
            handle.loop(-1, packetListener);
        } finally {
            handle.close();
        }
    }

}
