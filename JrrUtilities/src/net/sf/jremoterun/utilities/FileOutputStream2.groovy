package net.sf.jremoterun.utilities

import groovy.transform.CompileStatic

import java.util.logging.Logger

@CompileStatic
class FileOutputStream2 extends FileOutputStream {

    private static final Logger log = JrrClassUtils.getJdkLogForCurrentClass();

    public final File file;
    public boolean isClosedJrr;


    FileOutputStream2(String file) throws FileNotFoundException {
        this(file as File)
    }

    FileOutputStream2(File file) throws FileNotFoundException {
        super(file)
        this.file = file;
    }

    FileOutputStream2(File file, boolean append) throws FileNotFoundException {
        super(file, append)
        this.file = file;
    }

    @Override
    void close() throws IOException {
        isClosedJrr = true;
        super.close()
    }
}
