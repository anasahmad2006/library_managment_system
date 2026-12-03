package gui;

import lib.Book;
import lib.Library;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;

public class PanelReports extends JPanel {
    Library library;

    JPanel northPanel;
    JPanel centerPanel;

    RoundedPanel mostBorrow;
    RoundedPanel mostRead;
    RoundedPanel availBook;

    public JLabel availableBooksLabel;

    public JLabel mostBorrowHeader;
    public JLabel isbnLabel;
    public JLabel titleLabel;
    public JLabel authorLabel;
    public JLabel specLabel;
    public JLabel yearLabel;

    public JLabel mostReadAuthor;


    public PanelReports(Library library){
        this.library = library;
        this.setLayout(new BorderLayout());
        this.setOpaque(false);

        createPanelReports();
    }

    private void createNorthPanel(){
        this.northPanel = new JPanel();
        northPanel.setLayout(new BorderLayout());
        northPanel.setPreferredSize(new Dimension(0, 310));
        northPanel.setOpaque(false);
        northPanel.setBorder(new javax.swing.border.EmptyBorder(15, 40, 30, 40));

        this.availBook = new RoundedPanel(35);
        availBook.setLayout(new GridBagLayout());
        availBook.setBackground(new Color(211, 150, 77));

        availableBooksLabel = new JLabel("Available Book : " + library.availableBook());
        availableBooksLabel.setForeground(Color.WHITE);
        availableBooksLabel.setFont(new Font("Arial", Font.BOLD, 22));

        availBook.add(availableBooksLabel);
        this.northPanel.add(availBook, BorderLayout.CENTER);
        this.add(northPanel, BorderLayout.NORTH);
    }

    private void createCenterPanel(){
        this.centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(1, 2, 20, 0));
        centerPanel.setOpaque(false);
        centerPanel.setBorder(new javax.swing.border.EmptyBorder(30, 40, 15, 40));

        this.mostBorrow = new RoundedPanel(35);
        mostBorrow.setBackground(new Color(211, 150, 77));
        mostBorrow.setLayout(new GridLayout(6, 1, 0, 8));
        mostBorrow.setBorder(new EmptyBorder(25, 30, 25, 30));

        Book most = library.mostBorrowedBook();
        Font titleFont = new Font("Arial", Font.BOLD, 20);
        Font infoFont = new Font("Arial", Font.BOLD, 16);

        mostBorrowHeader = new JLabel("Most borrow books:");
        mostBorrowHeader.setFont(titleFont);
        mostBorrowHeader.setForeground(Color.WHITE);

        isbnLabel = new JLabel("ISBN  :  ");
        setupLabelStyle(isbnLabel, infoFont);

        titleLabel = new JLabel("Title  :  ");
        setupLabelStyle(titleLabel, infoFont);

        authorLabel = new JLabel("Author  :  ");
        setupLabelStyle(authorLabel, infoFont);

        specLabel = new JLabel("Specialization  :  ");
        setupLabelStyle(specLabel, infoFont);

        yearLabel = new JLabel("Publication Year  :  ");
        setupLabelStyle(yearLabel, infoFont);

        mostBorrow.add(mostBorrowHeader);
        mostBorrow.add(isbnLabel);
        mostBorrow.add(titleLabel);
        mostBorrow.add(authorLabel);
        mostBorrow.add(specLabel);
        mostBorrow.add(yearLabel);

        if (most != null) {
            isbnLabel.setText("ISBN  :  " + most.getIsbn());
            titleLabel.setText("Title  :  " + most.getTitle());
            authorLabel.setText("Author  :  " + most.getAuthor());
            specLabel.setText("Specialization  :  " + most.getSpecialization());
            yearLabel.setText("Publication Year  :  " + most.getPublicationYear());
        } else {
            isbnLabel.setText("No data available");
        }

        this.mostRead = new RoundedPanel(35);
        mostRead.setBorder(new javax.swing.border.EmptyBorder(25, 25, 25, 25));
        mostRead.setLayout(new GridBagLayout());
        mostRead.setBackground(new Color(211, 150, 77));

        String mostAuthor = library.mostAuthorRead();
        this.mostReadAuthor = new JLabel("Most read author : " + (mostAuthor != null ? mostAuthor : "No data"));
        mostReadAuthor.setForeground(Color.WHITE);
        mostReadAuthor.setFont(new Font("Arial", Font.BOLD, 20));

        mostRead.add(mostReadAuthor);

        this.centerPanel.add(mostBorrow);
        this.centerPanel.add(mostRead);
        this.add(centerPanel, BorderLayout.CENTER);
    }

    private void createPanelReports(){
        createNorthPanel();
        createCenterPanel();
    }

    private void setupLabelStyle(JLabel label, Font font) {
        label.setForeground(Color.WHITE);
        label.setFont(font);
    }


    public void updateBookCountLabel() {
        int currentCount = library.availableBook();
        availableBooksLabel.setText("Available Books: " + currentCount);
    }

    public void updateMostBorrowLabel(){
        Book currentMost = library.mostBorrowedBook();
        if (currentMost != null) {
            isbnLabel.setText("ISBN  :  " + currentMost.getIsbn());
            titleLabel.setText("Title  :  " + currentMost.getTitle());
            authorLabel.setText("Author  :  " + currentMost.getAuthor());
            specLabel.setText("Specialization  :  " + currentMost.getSpecialization());
            yearLabel.setText("Publication Year  :  " + currentMost.getPublicationYear());
        } else {
            isbnLabel.setText("No data available");
            titleLabel.setText("");
            authorLabel.setText("");
            specLabel.setText("");
            yearLabel.setText("");
        }
    }

    public void updateMostReadAuthor(){
        String currentMost = library.mostAuthorRead();
        mostReadAuthor.setText("Most read author : " + (currentMost != null ? currentMost : "No data"));
    }
}