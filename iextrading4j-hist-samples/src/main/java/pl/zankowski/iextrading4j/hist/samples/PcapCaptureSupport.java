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
        final InputStream input = Files.newInputStream(path);
        try {
            return new GZIPInputStream(input);
        } catch (final IOException | RuntimeException exception) {
            try {
                input.close();
            } catch (final IOException closeException) {
                exception.addSuppressed(closeException);
            }
            throw exception;
        }
    }

    public static PcapCapture open(final String pcapPath) throws IOException, PcapNativeException {
        final Path path = java.nio.file.Paths.get(pcapPath);
        if (!isGzip(path)) {
            return new PcapCapture(path, null);
        }
        final Path captureDirectory = java.nio.file.Paths.get(System.getProperty("user.home"), ".iextrading4j-hist");
        Files.createDirectories(captureDirectory);
        final Path extracted = Files.createTempFile(captureDirectory, "capture-", ".pcap");
        try {
            try (InputStream input = extractGzip(path)) {
                Files.copy(input, extracted, StandardCopyOption.REPLACE_EXISTING);
            }
            return new PcapCapture(extracted, extracted);
        } catch (final IOException | PcapNativeException | RuntimeException exception) {
            try {
                Files.deleteIfExists(extracted);
            } catch (final IOException cleanupException) {
                exception.addSuppressed(cleanupException);
            }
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

        private PcapCapture(final Path path, final Path extractedPath) throws PcapNativeException {
            this.extractedPath = extractedPath;
            this.handle = Pcaps.openOffline(path.toString(), PcapHandle.TimestampPrecision.NANO);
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
