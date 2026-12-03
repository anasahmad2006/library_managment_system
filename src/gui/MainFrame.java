package gui;



import lib.Library;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame{
    Library library;


    ImageIcon icon=new ImageIcon("/home/kinganas/IdeaProjects/library managment system/help/digitalLibrary.jpg");
    CardLayout cardLayout;
    JPanel sidebarPanel;
    JPanel contentPanel;

    RoundedButton mainPan;
    RoundedButton bookPan;
    RoundedButton memberPan;
    RoundedButton recordPan;
    RoundedButton reportPan;
    RoundedButton saveData;


    public MainFrame(Library library){
        this.library=library;
        //main frame info
        this.setLayout(new BorderLayout());
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Digital Library");
        this.setIconImage(icon.getImage());

        //====================

        //side par panel info
        this.sidebarPanel=new JPanel();
        sidebarPanel.setBackground(new Color(26, 36, 43));
        sidebarPanel.setPreferredSize(new Dimension(300, 0));
        sidebarPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        sidebarPanel.setLayout(new GridLayout(7, 1, 0, 10));
        this.add(sidebarPanel,BorderLayout.WEST);

        this.mainPan=new RoundedButton("Main Window",35);
        this.mainPan.setBackground(new Color(211, 150, 77));
        mainPan.setForeground(Color.WHITE);

        this.bookPan=new RoundedButton("Book Window",35);
        this.bookPan.setBackground(new Color(211, 150, 77));
        bookPan.setForeground(Color.WHITE);

        this.memberPan=new RoundedButton("Member Window",35);
        this.memberPan.setBackground(new Color(211, 150, 77));
        memberPan.setForeground(Color.WHITE);

        this.recordPan= new RoundedButton("Record Window",35);
        this.recordPan.setBackground(new Color(211, 150, 77));
        recordPan.setForeground(Color.WHITE);

        this.reportPan=new RoundedButton("Report Window",35);
        this.reportPan.setBackground(new Color(211, 150, 77));
        reportPan.setForeground(Color.WHITE);

        this.saveData= new RoundedButton("Save Data",35);
        this.recordPan.setBackground(new Color(211, 150, 77));
        recordPan.setForeground(Color.WHITE);

        sidebarPanel.add(mainPan);
        sidebarPanel.add(bookPan);
        sidebarPanel.add(memberPan);
        sidebarPanel.add(recordPan);
        sidebarPanel.add(reportPan);
        sidebarPanel.add(saveData);

        //====================

        //content panel info
        this.cardLayout = new CardLayout();
        this.contentPanel = new JPanel(cardLayout);
        this.add(contentPanel,BorderLayout.CENTER);
        this.contentPanel.setBackground(new Color(26, 36, 43));

        PanelReports reports=new PanelReports(library);
        PanelMain mainWin=new PanelMain(library);
        PanelRecords record=new PanelRecords(library);

        contentPanel.add(mainWin, "MainWindow");
        contentPanel.add(new PanelBook(library,reports,mainWin,record), "BookWindow");
        contentPanel.add(new PanelMember(library,mainWin), "MemberWindow");
        contentPanel.add(record, "RecordsWindow");
        contentPanel.add(reports, "ReportsWindow");

        //====================
        setupButtonActions();
        this.setVisible(true);
    }

    //method to switch content panels
    private void setupButtonActions(){
        mainPan.addActionListener(e -> cardLayout.show(contentPanel,"MainWindow"));
        bookPan.addActionListener(e -> cardLayout.show(contentPanel,"BookWindow"));
        memberPan.addActionListener(e -> cardLayout.show(contentPanel,"MemberWindow"));
        recordPan.addActionListener(e -> cardLayout.show(contentPanel,"RecordsWindow"));
        reportPan.addActionListener(e -> cardLayout.show(contentPanel,"ReportsWindow"));

        saveData.addActionListener(e -> {
            int dialogResult = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you saved the data ?",
                    "Confirm deletion",
                    JOptionPane.YES_NO_OPTION
            );
            if(dialogResult==JOptionPane.YES_OPTION){
                System.out.println("Saving data ...");
                library.saveData("book.txt",library.getBooks(),"Error save books");
                library.saveData("member.txt",library.getMembers(),"Error save members");
                library.saveData("borrowRecords.txt",library.getBorrowRecords(),"Error save borrow records");
                library.saveData("waitingQueue.txt",library.getWaitingQueue(),"Error save waiting Queue");
                System.out.println("Save is good");
            }
        });
    }
    //====================


}
