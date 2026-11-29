
import java.io.File;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;


public class FlowControl {

    /**
      * @param args
      */
    public static void main(String[] args) {
        // TODOAuto-generated method stub

        String fileaddress = new String("C:/Users/IMTIAZ/workspace/Flow_Test/src/example.ecore");
        // monitor a single file
            TimerTask task = new FileWatcher( new File(fileaddress) ) {
                protected void onChange( File file ) {
                    // here we code the action on a change
                    //System.out.println( "File "+ file.getName() +" have change !" );
                Parser parser = new ParserTest();
                parser.UbiCompToMUSICconverter(fileaddress);

                }
            };

            Timer timer = new Timer();
            // repeat the check every second
            timer.schedule( task , new Date(), 1000 );

    }

}
