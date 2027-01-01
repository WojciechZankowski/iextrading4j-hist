package pl.zankowski.iextrading4j.hist.options.sbe;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;

public final class SbeHeader {
    public static final int LENGTH = 8;

    private final short blockLength;
    private final short templateId;
    private final short schemaId;
    private final short version;

    public SbeHeader(final short blockLength, final short templateId,
                     final short schemaId, final short version) {
        this.blockLength = blockLength;
        this.templateId = templateId;
        this.schemaId = schemaId;
        this.version = version;
    }

    public static SbeHeader create(final byte[] bytes) {
        if (bytes == null || bytes.length < LENGTH) {
            throw new IllegalArgumentException("SBE header requires 8 bytes.");
        }
        final ByteBuffer buffer = ByteBuffer.wrap(bytes, 0, LENGTH)
                .order(ByteOrder.LITTLE_ENDIAN);
        return new SbeHeader(buffer.getShort(), buffer.getShort(),
                buffer.getShort(), buffer.getShort());
    }

    public short getBlockLength() {
        return blockLength;
    }

    public short getTemplateId() {
        return templateId;
    }

    public short getSchemaId() {
        return schemaId;
    }

    public short getVersion() {
        return version;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof SbeHeader)) return false;
        final SbeHeader that = (SbeHeader) o;
        return blockLength == that.blockLength && templateId == that.templateId
                && schemaId == that.schemaId && version == that.version;
    }

    @Override
    public int hashCode() {
        return Objects.hash(blockLength, templateId, schemaId, version);
    }
}
