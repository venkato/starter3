package net.sf.jremoterun.utilities.classpath.byteslice;

public interface ByteSliceWriteI extends ByteSliceI {

    void set(byte[] array, int offset, int length);

}
