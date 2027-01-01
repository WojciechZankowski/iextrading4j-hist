package pl.zankowski.iextrading4j.hist.samples;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.zip.GZIPInputStream;
import org.pcap4j.core.PcapHandle;
import org.pcap4j.core.PcapNativeException;
import org.pcap4j.core.Pcaps;
import org.pcap4j.packet.Packet;

public final class PcapCaptureSupport {

    private PcapCaptureSupport() {}

    public static boolean isGzip(final Path path) {
        final String name = path.getFileName().toString().toLowerCase();
        return name.endsWith(".pcap.gz") || name.endsWith(".cap.gz");
    }

    public static InputStream extractGzip(final Path path) throws IOException {
        return new GZIPInputStream(Files.newInputStream(path));
    }

    public static PcapCapture open(final String pcapPath) throws IOException, PcapNativeException {
        final Path path = java.nio.file.Paths.get(pcapPath);
        if (!isGzip(path)) {
            return new PcapCapture(Pcaps.openOffline(path.toString(), PcapHandle.TimestampPrecision.NANO), null);
        }
        final Path captureDirectory = java.nio.file.Paths.get(System.getProperty("user.home"), ".iextrading4j-hist");
        Files.createDirectories(captureDirectory);
        final Path extracted = Files.createTempFile(captureDirectory, "capture-", ".pcap");
        try (InputStream input = extractGzip(path)) {
            Files.copy(input, extracted, StandardCopyOption.REPLACE_EXISTING);
        }
        try {
            final PcapHandle handle = Pcaps.openOffline(extracted.toString(), PcapHandle.TimestampPrecision.NANO);
            return new PcapCapture(handle, extracted);
        } catch (final PcapNativeException | RuntimeException exception) {
            Files.deleteIfExists(extracted);
            throw exception;
        }
    }

    public static byte[] getTransportPayload(final Packet packet) {
        Packet current = packet;
        while (current != null) {
            if (current.getPayload() == null) {
                break;
            }
            current = current.getPayload();
        }
        if (current == null) {
            return new byte[0];
        }
        return current.getRawData();
    }

    public static final class PcapCapture implements AutoCloseable {
        private final PcapHandle handle;
        private final Path extractedPath;

        private PcapCapture(final PcapHandle handle, final Path extractedPath) {
            this.handle = handle;
            this.extractedPath = extractedPath;
        }

        public PcapHandle getHandle() {
            return handle;
        }

        @Override
        public void close() throws IOException {
            handle.close();
            if (extractedPath != null) {
                Files.deleteIfExists(extractedPath);
            }
        }
    }
}
