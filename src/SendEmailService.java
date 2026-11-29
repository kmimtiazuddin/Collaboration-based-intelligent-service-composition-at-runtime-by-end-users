package org.UbiMusic.Services;

import java.awt.Component;
import java.awt.Frame;
import java.awt.TextArea;
import java.awt.TextComponent;

public class SendEmailService{

    private static String from, to, title, msg;

    public void setfrom(String from){

        this.from = from;
    }

    public void setto(String to){

        this.to = to;
    }

    public void settitle(String title){

        this.title = title;

    }

    public void setmsg(String msg){

        this.msg = msg;
    }

    public void start(){
        Frame msgBox= new Frame();
        msgBox.setTitle("Email Sender");
        msgBox.setSize(500, 100);
        msgBox.setLocation(100, 100);

        TextArea textArea = new TextArea("default text for Email sender");

        String text = "A message has been sent from "+from+" to "+ to+ "\nwith title: "+ title+ " \nand having message: "+ msg;
        textArea.setText(text);


        msgBox.add(textArea);
        msgBox.setVisible(true);

        System.out.println();
        System.out.println("=======Email sender =========");
        System.out.println ("A message has been sent from "+from+" to "+ to+ "\nwith title: "+ title+ " \nand having message: "+msg);
        System.out.println();
    }

}
