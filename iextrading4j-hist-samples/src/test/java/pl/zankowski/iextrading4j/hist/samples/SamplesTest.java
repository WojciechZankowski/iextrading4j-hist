package pl.zankowski.iextrading4j.hist.samples;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.pcap4j.packet.Packet;
import org.pcap4j.packet.UdpPacket;
import org.pcap4j.packet.UnknownPacket;
import org.pcap4j.packet.namednumber.UdpPort;

class SamplesTest {

    @Test
    void topsRequiresOneCapturePath() {
        IllegalArgumentException missing =
                assertThrows(IllegalArgumentException.class, () -> TopsSample.main(new String[0]));
        assertEquals("Usage: TopsSample <pcap-file>", missing.getMessage());
        assertThrows(IllegalArgumentException.class, () -> TopsSample.main(new String[] {"first.pcap", "second.pcap"}));
    }

    @Test
    void deepRequiresOneCapturePath() {
        IllegalArgumentException missing =
                assertThrows(IllegalArgumentException.class, () -> DeepSample.main(new String[0]));
        assertEquals("Usage: DeepSample <pcap-file>", missing.getMessage());
        assertThrows(IllegalArgumentException.class, () -> DeepSample.main(new String[] {"first.pcap", "second.pcap"}));
    }

    @Test
    void deepPlusRequiresOneCapturePath() {
        IllegalArgumentException missing =
                assertThrows(IllegalArgumentException.class, () -> DeepPlusSample.main(new String[0]));
        assertEquals("Usage: DeepPlusSample <pcap-file>", missing.getMessage());
        assertThrows(
                IllegalArgumentException.class, () -> DeepPlusSample.main(new String[] {"first.pcap", "second.pcap"}));
    }

    @Test
    void extractsGzipCaptureBytes(@TempDir Path directory) throws Exception {
        final Path gzipPcap = directory.resolve("sample.pcap.gz");
        try (OutputStream output = Files.newOutputStream(gzipPcap);
                GZIPOutputStream gzip = new GZIPOutputStream(output)) {
            gzip.write(new byte[] {1, 2, 3});
        }

        assertTrue(PcapCaptureSupport.isGzip(gzipPcap));
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (InputStream input = PcapCaptureSupport.extractGzip(gzipPcap)) {
            final byte[] buffer = new byte[16];
            int count;
            while ((count = input.read(buffer)) != -1) {
                output.write(buffer, 0, count);
            }
        }
        assertArrayEquals(new byte[] {1, 2, 3}, output.toByteArray());
    }

    @Test
    void rejectsMalformedGzip(@TempDir Path directory) throws Exception {
        Path gzipPcap = directory.resolve("bad.pcap.gz");
        Files.write(gzipPcap, new byte[] {1, 2, 3});
        assertThrows(ZipException.class, () -> PcapCaptureSupport.extractGzip(gzipPcap));
    }

    @Test
    void removesTemporaryCaptureWhenGzipExtractionFails(@TempDir Path directory) throws Exception {
        Path gzipPcap = directory.resolve("bad.pcap.gz");
        Files.write(gzipPcap, new byte[] {1, 2, 3});
        String originalHome = System.getProperty("user.home");
        try {
            System.setProperty("user.home", directory.toString());
            assertThrows(ZipException.class, () -> PcapCaptureSupport.open(gzipPcap.toString()));
            try (Stream<Path> files = Files.list(directory.resolve(".iextrading4j-hist"))) {
                assertEquals(0, files.count());
            }
        } finally {
            System.setProperty("user.home", originalHome);
        }
    }

    @Test
    void gzipCaptureSupportRecognizesCompressedCaptureExtensions() {
        assertTrue(PcapCaptureSupport.isGzip(Paths.get("capture.cap.gz")));
        assertTrue(PcapCaptureSupport.isGzip(Paths.get("CAPTURE.PCAP.GZ")));
        assertFalse(PcapCaptureSupport.isGzip(Paths.get("capture.pcap")));
        assertFalse(PcapCaptureSupport.isGzip(Paths.get("capture.gz")));
    }

    @Test
    void extractsInnermostTransportPayload() {
        byte[] payload = {1, 2, 3};
        Packet packet = new UdpPacket.Builder()
                .srcPort(UdpPort.getInstance((short) 1000))
                .dstPort(UdpPort.getInstance((short) 1001))
                .payloadBuilder(new UnknownPacket.Builder().rawData(payload))
                .correctLengthAtBuild(true)
                .build();

        assertArrayEquals(payload, PcapCaptureSupport.getTransportPayload(packet));
        assertArrayEquals(payload, PcapCaptureSupport.getTransportPayload(packet.getPayload()));
    }

    @Test
    void nullPacketHasEmptyPayload() {
        assertArrayEquals(new byte[0], PcapCaptureSupport.getTransportPayload(null));
    }
}
