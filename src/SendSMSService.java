package org.UbiMusic.Services;

import java.awt.Frame;
import java.awt.TextArea;

public class SendSMSService{

    private static String to, message;

    public void setto(String to){

        this.to = to;
    }


    public void setmessage(String message){

        this.message = message;
    }

    public void start(){
        Frame msgBox= new Frame();
        msgBox.setTitle("SMS Sender");
        msgBox.setSize(500, 100);
        msgBox.setLocation(650, 100);

        TextArea textArea = new TextArea("default text for SMS Sender");

        String text = "A text message has been sent to "+ to+ "\nwith message "+message;
        textArea.setText(text);

        msgBox.add(textArea);

        msgBox.setVisible(true);

        System.out.println();
        System.out.println("=======SMS sender =========");
        System.out.println ("A text message has been sent to "+ to+ "\nwith message "+message);
        System.out.println();
    }

}
