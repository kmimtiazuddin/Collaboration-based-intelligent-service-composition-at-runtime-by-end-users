import java.util.*;
import java.io.*;

public abstract class FileWatcher extends TimerTask {
    private long timeStamp;
    private File file;
    private long length;

    public FileWatcher( File file ) {
        this.file = file;
        this.length = file.length();
        this.timeStamp = file.lastModified();
    }

    public final void run() {
        long timeStamp = file.lastModified();

        if( this.timeStamp != timeStamp ) {

            if(this.length != file.length()){
            this.length = file.length();
            this.timeStamp = timeStamp;
            onChange(file);
            }
        }
    }

    protected abstract void onChange( File file );
}
