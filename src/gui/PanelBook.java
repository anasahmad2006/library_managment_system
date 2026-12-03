package gui;

import lib.Book;
import lib.Library;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelBook extends JPanel {
    Library library;
    PanelReports reports;
    PanelMain mainWin;
    PanelRecords records;

    JPanel topBar;
    JPanel informationBooks;

    RoundedButton addBook;
    RoundedButton editInfoBook;
    RoundedButton deleteBook;
    RoundedButton searchButton;
    JTextField search;
    RoundedButton borrowBook;
    RoundedButton returnBook;

    JTable infoBooks;
    DefaultTableModel model;

    Color fieldBg =new Color(211, 150, 77).darker();
    Font fieldFont = new Font("Arial", Font.BOLD, 14);

    public PanelBook(Library library,PanelReports reports,PanelMain mainWin,PanelRecords records) {
        this.library=library;
        this.reports=reports;
        this.mainWin=mainWin;
        this.records=records;

        //book panel info
        this.setLayout(new BorderLayout());
        this.setOpaque(false);
        //====================
    createTopBarPanel();
    createInformationPanel();
    workButtons();
    loadBooksFromLibrary();
    }


    //topBar panel info
    public void createTopBarPanel(){
        topBar=new JPanel();
        topBar.setPreferredSize(new Dimension(0,80));
        this.topBar.setOpaque(false);
        this.add(topBar,BorderLayout.NORTH);
        topBar.setLayout(new FlowLayout());

        this.addBook=new RoundedButton("Add",35);
        addBook.setBackground(new Color(211, 150, 77));
        addBook.setForeground(Color.WHITE);
        addBook.setFont(new Font("Arial", Font.BOLD, 20));

        this.editInfoBook=new RoundedButton("Edit",35);
        editInfoBook.setBackground(new Color(211, 150, 77));
        editInfoBook.setForeground(Color.WHITE);
        editInfoBook.setFont(new Font("Arial", Font.BOLD, 20));

        this.deleteBook=new RoundedButton("Delete",35);
        deleteBook.setBackground(new Color(211, 150, 77));
        deleteBook.setForeground(Color.WHITE);
        deleteBook.setFont(new Font("Arial", Font.BOLD, 20));

        this.searchButton=new RoundedButton("Search",35);
        searchButton.setBackground(new Color(211, 150, 77));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFont(new Font("Arial", Font.BOLD, 20));

        this.search=new JTextField();
        search.setPreferredSize(new Dimension(210,30));
        search.setBackground(new Color(211, 150, 77).darker());
        search.setForeground(Color.WHITE);
        search.setCaretColor(Color.WHITE);
        search.setFont(new Font("Arial", Font.BOLD, 20));

        this.borrowBook=new RoundedButton("Borrow Book",35);
        borrowBook.setBackground(new Color(211, 150, 77));
        borrowBook.setForeground(Color.WHITE);
        borrowBook.setFont(new Font("Arial", Font.BOLD, 20));

        this.returnBook=new RoundedButton("Return Book",35);
        returnBook.setBackground(new Color(211, 150, 77));
        returnBook.setForeground(Color.WHITE);
        returnBook.setFont(new Font("Arial", Font.BOLD, 20));


        topBar.add(addBook);
        topBar.add(editInfoBook);
        topBar.add(deleteBook);
        topBar.add(searchButton);
        topBar.add(search);
        topBar.add(borrowBook);
        topBar.add(returnBook);

    }


    //information Panel info
    public void createInformationPanel(){
        this.informationBooks=new JPanel();
        this.informationBooks.setOpaque(false);
        informationBooks.setLayout(new BorderLayout());


        String[] columns = {"ISBN", "Title", "author", "specialization","publicationYear","copies","borrowCount"};
        this.model = new DefaultTableModel(columns, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        infoBooks = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(infoBooks);

        Color mustardColor = new Color(211, 150, 77);

        infoBooks.setBackground(mustardColor);
        infoBooks.setForeground(Color.WHITE);
        infoBooks.setFont(new Font("Arial", Font.PLAIN, 14));
        infoBooks.setRowHeight(30);
        informationBooks.add(scrollPane, BorderLayout.CENTER);

        infoBooks.getTableHeader().setBackground(mustardColor.darker());
        infoBooks.getTableHeader().setForeground(Color.WHITE);
        infoBooks.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        scrollPane.getViewport().setBackground(mustardColor);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        this.add(informationBooks,BorderLayout.CENTER);

    }
    //====================


    //work buttons
    public void workButtons(){

        addBook.addActionListener(e -> {
            JFrame addInfoBook = new JFrame("Add");
            addInfoBook.setIconImage(new ImageIcon("help\\digitalLibrary.jpg").getImage());
            addInfoBook.setSize(550, 350);
            addInfoBook.setLocationRelativeTo(null);
            addInfoBook.setLayout(new BorderLayout());
            addInfoBook.getContentPane().setBackground(new Color(26, 36, 43));

            JPanel editInfo = new JPanel();
            editInfo.setOpaque(false);
            editInfo.setBackground(new Color(26, 36, 43));
            editInfo.setLayout(new GridLayout(6, 2, 10, 15));
            editInfo.setBorder(new EmptyBorder(20, 35, 20, 35));


            JTextField ISBNText = new JTextField();
            setupFieldStyle(ISBNText, fieldBg, fieldFont);

            ISBNText.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyTyped(java.awt.event.KeyEvent evt) {
                    char c = evt.getKeyChar();
                    if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE && c != java.awt.event.KeyEvent.VK_DELETE) {
                        evt.consume();
                    }
                }
            });

            JTextField titleText = new JTextField();
            setupFieldStyle(titleText, fieldBg, fieldFont);

            JTextField authorText = new JTextField();
            setupFieldStyle(authorText, fieldBg, fieldFont);

            JTextField publicationYearText = new JTextField();
            setupFieldStyle(publicationYearText, fieldBg, fieldFont);

            publicationYearText.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyTyped(java.awt.event.KeyEvent evt) {
                    char c = evt.getKeyChar();
                    if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE && c != java.awt.event.KeyEvent.VK_DELETE) {
                        evt.consume();
                    }
                }
            });

            JTextField specializationText = new JTextField();
            setupFieldStyle(specializationText, fieldBg, fieldFont);

            JTextField copiesText = new JTextField();
            setupFieldStyle(copiesText, fieldBg, fieldFont);

            copiesText.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyTyped(java.awt.event.KeyEvent evt) {
                    char c = evt.getKeyChar();
                    if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE && c != java.awt.event.KeyEvent.VK_DELETE) {
                        evt.consume();
                    }
                }
            });

            RoundedButton confirm = new RoundedButton("Confirm", 0);

            editInfo.add(createRoundedLabel("Enter ISBN : "));
            editInfo.add(ISBNText);
            editInfo.add(createRoundedLabel("Enter title : "));
            editInfo.add(titleText);
            editInfo.add(createRoundedLabel("Enter author : "));
            editInfo.add(authorText);
            editInfo.add(createRoundedLabel("Enter publication year : "));
            editInfo.add(publicationYearText);
            editInfo.add(createRoundedLabel("Enter specialization : "));
            editInfo.add(specializationText);
            editInfo.add(createRoundedLabel("Enter number of copies : "));
            editInfo.add(copiesText);

            addInfoBook.add(editInfo, BorderLayout.CENTER);
            addInfoBook.add(confirm, BorderLayout.SOUTH);
            addInfoBook.setVisible(true);

            confirm.addActionListener(ev -> {

                String isbn = ISBNText.getText().trim();
                String title = titleText.getText().trim();
                String author = authorText.getText().trim();
                String specialization = specializationText.getText().trim();
                String publicationYear = publicationYearText.getText().trim();
                String copies = copiesText.getText().trim();

                if (isbn.isEmpty() || title.isEmpty() || publicationYear.isEmpty() || copies.isEmpty()) {
                    JOptionPane.showMessageDialog(addInfoBook, "Please fill all fields!");
                    return;
                }

                try {
                    int isbnInt = Integer.parseInt(isbn.replaceAll("[^0-9]", ""));
                    int yearInt = Integer.parseInt(publicationYear);
                    int copiesInt = Integer.parseInt(copies);

                    Book newBook = new Book(isbnInt, title, author, yearInt, specialization, copiesInt);
                    Book existingBook = library.searchBook(isbnInt);

                    if (existingBook != null) {
                        library.addBook(newBook);


                        boolean foundInTable = false;
                        for (int i = 0; i < model.getRowCount(); i++) {
                            int tableIsbn = Integer.parseInt(model.getValueAt(i, 0).toString());
                            if (tableIsbn == isbnInt) {
                                int currentCopies = Integer.parseInt(model.getValueAt(i, 5).toString());
                                model.setValueAt(String.valueOf(currentCopies + copiesInt), i, 5);
                                foundInTable = true;
                                break;
                            }
                        }

                        if (!foundInTable) {
                            String[] rowData = {
                                    String.valueOf(existingBook.getIsbn()),
                                    existingBook.getTitle(),
                                    existingBook.getAuthor(),
                                    existingBook.getSpecialization(),
                                    String.valueOf(existingBook.getPublicationYear()),
                                    String.valueOf(existingBook.getCopies()),
                                    String.valueOf(existingBook.getBorrowCount())
                            };
                            model.addRow(rowData);
                        }

                        JOptionPane.showMessageDialog(addInfoBook, "Book already exists. Copies updated successfully!");
                    } else {
                        library.addBook(newBook);
                        mainWin.updateTotalBook();
                        reports.updateBookCountLabel();
                        reports.updateMostBorrowLabel();
                        reports.updateMostReadAuthor();
                        String[] rowData = {
                                String.valueOf(newBook.getIsbn()),
                                newBook.getTitle(),
                                newBook.getAuthor(),
                                newBook.getSpecialization(),
                                String.valueOf(newBook.getPublicationYear()),
                                String.valueOf(newBook.getCopies()),
                                "0"
                        };
                        model.addRow(rowData);
                        JOptionPane.showMessageDialog(this, "New Book info Added successfully!");
                    }

                    addInfoBook.dispose();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addInfoBook, "Please enter valid numbers!");
                }
            });
        });


        editInfoBook.addActionListener(e ->{
            int selectedRow = infoBooks.getSelectedRow();
            if(selectedRow != -1){
                JFrame editInfoBookFrame=new JFrame("Edit");
                editInfoBookFrame.setIconImage(new ImageIcon("help\\digitalLibrary.jpg").getImage());
                editInfoBookFrame.setSize(550,350);
                editInfoBookFrame.setLocationRelativeTo(null);
                editInfoBookFrame.setLayout(new BorderLayout());
                editInfoBookFrame.getContentPane().setBackground(new Color(26, 36, 43));


                JPanel editInfo=new JPanel();
                editInfo.setOpaque(false);
                editInfo.setBackground(new Color(26, 36, 43));
                editInfo.setLayout(new GridLayout(5,2,10, 15));
                editInfo.setBorder(new EmptyBorder(20, 35, 20, 35));

                int currentIsbn=Integer.parseInt(infoBooks.getValueAt(selectedRow,0).toString());
                String currentTitle = infoBooks.getValueAt(selectedRow, 1).toString();
                String currentAuthor = infoBooks.getValueAt(selectedRow, 2).toString();
                String currentYear = infoBooks.getValueAt(selectedRow, 4).toString();
                String currentSpec = infoBooks.getValueAt(selectedRow, 3).toString();
                String currentCopies = infoBooks.getValueAt(selectedRow, 5).toString();


                JTextField titleText=new JTextField(currentTitle);
                setupFieldStyle(titleText, fieldBg, fieldFont);

                JTextField authorText=new JTextField(currentAuthor);
                setupFieldStyle(authorText, fieldBg, fieldFont);

                JTextField publicationYearText=new JTextField(currentYear);
                setupFieldStyle(publicationYearText, fieldBg, fieldFont);

                JTextField specializationText=new JTextField(currentSpec);
                setupFieldStyle(specializationText, fieldBg, fieldFont);

                JTextField copiesText=new JTextField(currentCopies);
                setupFieldStyle(copiesText, fieldBg, fieldFont);

                RoundedButton confirm=new RoundedButton("Confirm",0);


                editInfo.add(createRoundedLabel("Enter new title : "));
                editInfo.add(titleText);
                editInfo.add(createRoundedLabel("Enter new author : "));
                editInfo.add(authorText);
                editInfo.add(createRoundedLabel("Enter new publication year : "));
                editInfo.add(publicationYearText);
                editInfo.add(createRoundedLabel("Enter new specialization : "));
                editInfo.add(specializationText);
                editInfo.add(createRoundedLabel("Enter new number of copies : "));
                editInfo.add(copiesText);

                editInfoBookFrame.add(editInfo,BorderLayout.CENTER);
                editInfoBookFrame.add(confirm,BorderLayout.SOUTH);
                editInfoBookFrame.setVisible(true);

                confirm.addActionListener(ev -> {
                    String newTitle=titleText.getText().trim();
                    String newAuthor=authorText.getText().trim();
                    String newPublicationYear=publicationYearText.getText().trim();
                    String newSpecialization=specializationText.getText().trim();
                    String newCopies=copiesText.getText().trim();

                    int pubYear=Integer.parseInt(newPublicationYear);
                    int cop=Integer.parseInt(newCopies);
                    library.editBook(currentIsbn,newTitle,newAuthor,pubYear,newSpecialization,cop);
                    reports.updateBookCountLabel();
                    reports.updateMostBorrowLabel();
                    reports.updateMostReadAuthor();

                    model.setValueAt(newTitle, selectedRow, 1);
                    model.setValueAt(newAuthor, selectedRow, 2);
                    model.setValueAt(newSpecialization, selectedRow, 3);
                    model.setValueAt(newPublicationYear, selectedRow, 4);
                    model.setValueAt(newCopies, selectedRow, 5);


                    editInfoBookFrame.dispose();
                    JOptionPane.showMessageDialog(this, "Book info updated successfully!");
                });

            }
            else {
                JOptionPane.showMessageDialog(this, "Please first select the book you want to edit !");
            }
        });


        deleteBook.addActionListener(e ->
        {
            int selectedRow = infoBooks.getSelectedRow();

            if (selectedRow != -1) {
                String isbnToDelete = infoBooks.getValueAt(selectedRow, 0).toString();
                int dialogResult = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you deleted the book with the number: " + isbnToDelete + "？",
                        "Confirm deletion",
                        JOptionPane.YES_NO_OPTION
                );

                if (dialogResult == JOptionPane.YES_OPTION) {
                    library.deleteBook(Integer.parseInt((infoBooks.getValueAt(selectedRow,0)).toString()));
                    mainWin.updateTotalBook();
                    reports.updateBookCountLabel();
                    reports.updateMostBorrowLabel();
                    reports.updateMostReadAuthor();

                    model.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(this, "The book has been successfully deleted!");
                }

            } else {
                JOptionPane.showMessageDialog(this, "Please first select the book you want to delete from the table!");
            }
        });
        search.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE && c != java.awt.event.KeyEvent.VK_DELETE) {
                    evt.consume();
                }
            }
        });

        searchButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                String searchText = search.getText().trim();

                if (searchText.isEmpty()) {
                    infoBooks.clearSelection();
                    javax.swing.JOptionPane.showMessageDialog(null, "Please enter an ISBN to search.");
                    return;
                }

                int isbnSearch = Integer.parseInt(searchText);
                Book searchBook = library.searchBook(isbnSearch);

                if (searchBook != null) {

                    int rowCount = infoBooks.getRowCount();
                    int isbnColumnIndex = 0;

                    for (int i = 0; i < rowCount; i++) {
                        if (infoBooks.getValueAt(i, isbnColumnIndex) != null) {
                            String tableIsbn = infoBooks.getValueAt(i, isbnColumnIndex).toString().trim();

                            if (tableIsbn.equals(searchText)) {
                                infoBooks.setRowSelectionInterval(i, i);
                                infoBooks.scrollRectToVisible(infoBooks.getCellRect(i, 0, true));


                                break;
                            }
                        }
                    }

                } else {
                    infoBooks.clearSelection();
                    javax.swing.JOptionPane.showMessageDialog(
                            null,
                            "The book not found in library",
                            "Not Found",
                            javax.swing.JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });


        borrowBook.addActionListener(e -> {
            JFrame borrowFrame = new JFrame("Borrow Book");
            borrowFrame.setIconImage(new ImageIcon("help\\digitalLibrary.jpg").getImage());
            borrowFrame.setSize(600, 300);
            borrowFrame.setLocationRelativeTo(null);
            borrowFrame.setLayout(new BorderLayout());
            borrowFrame.getContentPane().setBackground(new Color(26, 36, 43));

            JPanel borrowPanel = new JPanel();
            borrowPanel.setOpaque(false);
            borrowPanel.setLayout(new GridLayout(3, 2, 20, 20));
            borrowPanel.setBorder(new EmptyBorder(30, 35, 15, 35));

            JTextField isbnBorrowBook = new JTextField();
            setupFieldStyle(isbnBorrowBook, fieldBg, fieldFont);
            isbnBorrowBook.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyTyped(java.awt.event.KeyEvent evt) {
                    char c = evt.getKeyChar();
                    if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE && c != java.awt.event.KeyEvent.VK_DELETE) {
                        evt.consume();
                    }
                }
            });

            JTextField membershipNumberWantToBorrow = new JTextField();
            setupFieldStyle(membershipNumberWantToBorrow, fieldBg, fieldFont);
            membershipNumberWantToBorrow.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyTyped(java.awt.event.KeyEvent evt) {
                    char c = evt.getKeyChar();
                    if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE && c != java.awt.event.KeyEvent.VK_DELETE) {
                        evt.consume();
                    }
                }
            });
            String[] days = new String[31];
            for (int i = 0; i < 31; i++) days[i] = String.valueOf(i + 1);
            String[] months = new String[12];
            for (int i = 0; i < 12; i++) months[i] = String.valueOf(i + 1);
            String[] years = {"2026", "2027", "2028", "2029", "2030","2031"};

            JComboBox<String> dayBox = new JComboBox<>(days);
            JComboBox<String> monthBox = new JComboBox<>(months);
            JComboBox<String> yearBox = new JComboBox<>(years);

            Color comboBg = new Color(36, 48, 58);
            dayBox.setBackground(comboBg); dayBox.setForeground(Color.WHITE); dayBox.setFont(fieldFont);
            monthBox.setBackground(comboBg); monthBox.setForeground(Color.WHITE); monthBox.setFont(fieldFont);
            yearBox.setBackground(comboBg); yearBox.setForeground(Color.WHITE); yearBox.setFont(fieldFont);

            JPanel datePanel = new JPanel(new GridLayout(1, 3, 10, 0));
            datePanel.setOpaque(false);
            datePanel.add(dayBox);
            datePanel.add(monthBox);
            datePanel.add(yearBox);

            borrowPanel.add(createRoundedLabel("Enter isbn book to borrow:"));
            borrowPanel.add(isbnBorrowBook);

            borrowPanel.add(createRoundedLabel("Enter membership number:"));
            borrowPanel.add(membershipNumberWantToBorrow);

            borrowPanel.add(createRoundedLabel("Expected return date (D / M / Y) :"));
            borrowPanel.add(datePanel);

            JPanel buttonPanel = new JPanel();
            buttonPanel.setOpaque(false);
            buttonPanel.setBorder(new EmptyBorder(0, 35, 25, 35));
            buttonPanel.setLayout(new BorderLayout());

            RoundedButton confirmBorrowBtn = new RoundedButton("Confirm Borrow", 35);
            confirmBorrowBtn.setFont(fieldFont);
            confirmBorrowBtn.setBackground(new Color(212, 146, 74));
            confirmBorrowBtn.setForeground(Color.WHITE);
            confirmBorrowBtn.setFocusPainted(false);
            confirmBorrowBtn.setPreferredSize(new Dimension(0, 45));

            confirmBorrowBtn.addActionListener(confirmEvent -> {

                if (isbnBorrowBook.getText().trim().isEmpty() || membershipNumberWantToBorrow.getText().trim().isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(borrowFrame, "Please fill all fields.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int isbnBook = Integer.parseInt(isbnBorrowBook.getText().trim());
                int membershipNumber = Integer.parseInt(membershipNumberWantToBorrow.getText().trim());

                try {
                    int day = Integer.parseInt((String) dayBox.getSelectedItem());
                    int month = Integer.parseInt((String) monthBox.getSelectedItem());
                    int year = Integer.parseInt((String) yearBox.getSelectedItem());

                    java.time.LocalDate returnDate = java.time.LocalDate.of(year, month, day);

                    String resultMessage = library.loanBook(membershipNumber, isbnBook, returnDate);

                    int messageType = resultMessage.contains("Success") ?
                            javax.swing.JOptionPane.INFORMATION_MESSAGE : javax.swing.JOptionPane.WARNING_MESSAGE;

                    javax.swing.JOptionPane.showMessageDialog(borrowFrame, resultMessage, "Borrow Status", messageType);

                    if (resultMessage.contains("Success")) {
                        loadBooksFromLibrary();

                        if (records != null) {
                            records.refreshWaitingTable();
                            records.refreshRecordTable();
                        }

                        if (reports != null) {
                            reports.updateBookCountLabel();
                            reports.updateMostBorrowLabel();
                        }

                        borrowFrame.dispose();
                    }

                } catch (java.time.DateTimeException ex) {
                    javax.swing.JOptionPane.showMessageDialog(borrowFrame, "Invalid date selection! Please check the calendar.", "Date Error", javax.swing.JOptionPane.ERROR_MESSAGE);
                }
            });

            buttonPanel.add(confirmBorrowBtn, BorderLayout.CENTER);
            borrowFrame.add(borrowPanel, BorderLayout.CENTER);
            borrowFrame.add(buttonPanel, BorderLayout.SOUTH);
            borrowFrame.setVisible(true);
        });



        returnBook.addActionListener(e->{
            JFrame returnFrame=new JFrame("Return Book");
            returnFrame.setIconImage(new ImageIcon("help\\digitalLibrary.jpg").getImage());
            returnFrame.setSize(550,240);
            returnFrame.setLocationRelativeTo(null);
            returnFrame.setLayout(new BorderLayout());
            returnFrame.getContentPane().setBackground(new Color(26, 36, 43));

            JPanel returnPanel=new JPanel();
            returnPanel.setOpaque(false);
            returnPanel.setLayout(new GridLayout(2, 2, 20, 20));
            returnPanel.setBorder(new EmptyBorder(30, 35, 15, 35));

            JTextField isbnReturnBook = new JTextField();
            setupFieldStyle(isbnReturnBook, fieldBg, fieldFont);
            isbnReturnBook.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyTyped(java.awt.event.KeyEvent evt) {
                    char c = evt.getKeyChar();
                    if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE && c != java.awt.event.KeyEvent.VK_DELETE) {
                        evt.consume();
                    }
                }
            });

            JTextField membershipNumberWantToReturn = new JTextField();
            setupFieldStyle(membershipNumberWantToReturn, fieldBg, fieldFont);
            membershipNumberWantToReturn.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyTyped(java.awt.event.KeyEvent evt) {
                    char c = evt.getKeyChar();
                    if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE && c != java.awt.event.KeyEvent.VK_DELETE) {
                        evt.consume();
                    }
                }
            });

            returnPanel.add(createRoundedLabel("Enter isbn book to return: "));
            returnPanel.add(isbnReturnBook);
            returnPanel.add(createRoundedLabel("Enter membership number: "));
            returnPanel.add(membershipNumberWantToReturn);


            JPanel buttonPanel = new JPanel();
            buttonPanel.setOpaque(false);
            buttonPanel.setBorder(new EmptyBorder(0, 35, 25, 35));
            buttonPanel.setLayout(new BorderLayout());

            RoundedButton confirmReturnBtn = new RoundedButton("Confirm Return", 35);
            confirmReturnBtn.setFont(fieldFont);
            confirmReturnBtn.setBackground(new Color(212, 146, 74));
            confirmReturnBtn.setForeground(Color.WHITE);
            confirmReturnBtn.setFocusPainted(false);
            confirmReturnBtn.setPreferredSize(new Dimension(0, 45));


            confirmReturnBtn.addActionListener(confirmEvent -> {
                if (isbnReturnBook.getText().trim().isEmpty() || membershipNumberWantToReturn.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(returnFrame, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int isbnBook = Integer.parseInt(isbnReturnBook.getText().trim());
                int membershipNumber = Integer.parseInt(membershipNumberWantToReturn.getText().trim());

                String resultMessage = library.returnBook(membershipNumber, isbnBook);

                JOptionPane.showMessageDialog(returnFrame, resultMessage, "Return Status", JOptionPane.INFORMATION_MESSAGE);

                if (resultMessage.contains("Successfully")) {

                    loadBooksFromLibrary();

                    if (records != null) {
                        records.refreshWaitingTable();
                        records.refreshRecordTable();
                    }

                    if (reports != null) {
                        reports.updateBookCountLabel();
                        reports.updateMostBorrowLabel();
                    }

                    returnFrame.dispose();
                }


            });

            buttonPanel.add(confirmReturnBtn);
            returnFrame.add(returnPanel,BorderLayout.CENTER);
            returnFrame.add(buttonPanel,BorderLayout.SOUTH);
            returnFrame.setVisible(true);
        });
    }
    //====================


    //helped methods
    private JPanel createRoundedLabel(String text) {
        RoundedPanel panel = new RoundedPanel(35);
        panel.setBackground(new Color(211, 150, 77));
        panel.setLayout(new GridBagLayout());

        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 14));

        panel.add(label);
        return panel;
    }


    private void setupFieldStyle(JTextField field, Color bg, Font font) {
        field.setBackground(bg);
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setFont(font);
        field.setBorder(BorderFactory.createLineBorder(new Color(211, 150, 77), 1));
    }

    //====================

    private void loadBooksFromLibrary() {
        if (model != null) {
            model.setRowCount(0);
        }

        if (library.getBooks() != null && library.getBooks().root != null) {
            populateTable(library.getBooks().root);
        }
    }

    private void populateTable(lib.Node<Book> node) {
        if (node == null) {
            return;
        }
        Book b = node.data;
        String[] rowData = {
                String.valueOf(b.getIsbn()),
                b.getTitle(),
                b.getAuthor(),
                b.getSpecialization(),
                String.valueOf(b.getPublicationYear()),
                String.valueOf(b.getCopies()),
                String.valueOf(b.getBorrowCount())
        };
        model.addRow(rowData);
        populateTable(node.left);
        populateTable(node.right);
    }

}
