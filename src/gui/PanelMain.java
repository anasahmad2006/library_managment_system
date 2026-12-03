package gui;

import lib.Library;

import javax.swing.*;
import java.awt.*;

public class PanelMain extends JPanel {
    Library library;
    ImageIcon background;
    JPanel welcomePan;
    JPanel informationPan;

    JLabel numMember;
    JLabel totBooks;


    public PanelMain(Library library){
        this.library=library;
        //main panel info
        this.setLayout(new BorderLayout());
        this.setOpaque(false);
        //====================
        createWelcomePanel();
        createInformationPanel();

    }

    //welcome panel info
    public void createWelcomePanel(){
        this.welcomePan=new JPanel();
        welcomePan.setLayout(new BorderLayout());
        this.welcomePan.setOpaque(false);

        welcomePan.setPreferredSize(new Dimension(0,300));
        this.background=new ImageIcon("/home/kinganas/IdeaProjects/library managment system/help/background.jpg");
        Image scaledImage = background.getImage().getScaledInstance(970, 270, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        JLabel bg=new JLabel(scaledIcon);


        welcomePan.add(bg,BorderLayout.CENTER);
        this.add(welcomePan,BorderLayout.NORTH);
    }
    //====================


    //information panel info
    public void createInformationPanel(){
        this.informationPan=new JPanel();
        informationPan.setLayout(new GridLayout(1, 2, 20, 0));
        this.add(informationPan,BorderLayout.CENTER);
        this.informationPan.setOpaque(false);

        JPanel p1 = new RoundedPanel(35); p1.setBackground(new Color(211, 150, 77));
        p1.setLayout(new GridBagLayout());
        totBooks=new JLabel("Total Books : " +library.totalBooks());

        totBooks.setForeground(Color.WHITE);
        totBooks.setFont(new Font("Arial", Font.BOLD, 18));
        p1.add(totBooks);




        JPanel p3 = new RoundedPanel(35); p3.setBackground(new Color(211, 150, 77));
        p3.setLayout(new GridBagLayout());
        numMember=new JLabel("Number of members : " + library.totalMembers());

        numMember.setForeground(Color.WHITE);
        numMember.setFont(new Font("Arial",Font.BOLD,18));
        p3.add(numMember);


        informationPan.add(p1);

        informationPan.add(p3);
    }
    //====================


    //update Info
    public void updateTotalBook(){

        totBooks.setText("Total Books : "+library.totalBooks());
    }
    public void updateTotalMember(){
        numMember.setText("Number of members : "+ library.totalMembers());
    }
    //====================


}
