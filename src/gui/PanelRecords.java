package gui;

import lib.Book;
import lib.BorrowingRecords;
import lib.Library;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class PanelRecords extends JPanel {
    Library library;

    JPanel leftWaitingPanel;
    JPanel rightRecordPanel;

    RoundedPanel waitingLab;
    JPanel infoWaiting;

    RoundedPanel recordLab;
    JPanel infoRecord;

    DefaultTableModel modelWaiting;
    DefaultTableModel modelRecord;

    JTable waiting;
    JTable record;

    JPanel searchPanel;
    JTextField searchBorrowRecord;
    RoundedButton searchButton;


    Color mustardColor = new Color(211, 150, 77);

    public PanelRecords (Library library){
        this.library=library;

        this.setLayout(new GridLayout(1,2,20,20));
        this.setOpaque(false);
        createLeftPanel();
        createRightPanel();

        workSearchButton();

        refreshWaitingTable();
        refreshRecordTable();
    }


    private void createLeftPanel(){
        this.leftWaitingPanel=new JPanel();
        leftWaitingPanel.setOpaque(false);
        leftWaitingPanel.setLayout(new BorderLayout());

        leftWaitingPanel.setBorder(new EmptyBorder(20, 15, 20, 10));

        this.waitingLab=new RoundedPanel(35);
        waitingLab.setLayout(new GridBagLayout());
        waitingLab.setBackground(mustardColor);
        waitingLab.setPreferredSize(new Dimension(0,50));

        JLabel labL=new JLabel("Waiting Queue");
        labL.setForeground(Color.WHITE);
        labL.setFont(new Font("Arial", Font.BOLD, 18));
        waitingLab.add(labL);

        String[] columns={"ISBN Book","Membership Number","Request Date"};
        this.modelWaiting=new DefaultTableModel(columns, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        this.waiting=new JTable(modelWaiting);

        JScrollPane scrollPane=new JScrollPane(waiting);

        waiting.setBackground(mustardColor);
        waiting.setForeground(Color.WHITE);
        waiting.setFont(new Font("Arial", Font.PLAIN, 14));
        waiting.setRowHeight(30);


        waiting.getTableHeader().setBackground(mustardColor.darker());
        waiting.getTableHeader().setForeground(Color.WHITE);
        waiting.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));


        scrollPane.getViewport().setBackground(mustardColor);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        infoWaiting = new JPanel(new BorderLayout());
        infoWaiting.setOpaque(false);

        infoWaiting.add(Box.createVerticalStrut(10), BorderLayout.NORTH);
        infoWaiting.add(scrollPane, BorderLayout.CENTER);

        leftWaitingPanel.add(infoWaiting, BorderLayout.CENTER);

        leftWaitingPanel.add(waitingLab, BorderLayout.NORTH);

        this.add(leftWaitingPanel);
    }


    private void createRightPanel(){
        this.rightRecordPanel=new JPanel();
        rightRecordPanel.setOpaque(false);
        rightRecordPanel.setLayout(new BorderLayout());
        rightRecordPanel.setBorder(new EmptyBorder(20, 10, 20, 15));

        this.recordLab=new RoundedPanel(35);
        recordLab.setLayout(new GridBagLayout());
        recordLab.setBackground(mustardColor);
        recordLab.setPreferredSize(new Dimension(0,50));

        JLabel labR=new JLabel("Record Borrow");
        labR.setForeground(Color.WHITE);
        labR.setFont(new Font("Arial", Font.BOLD, 18));
        recordLab.add(labR);

        this.searchPanel=new JPanel();
        searchPanel.setOpaque(false);
        searchPanel.setLayout(new FlowLayout());

        searchPanel.setBorder(new EmptyBorder(8, 0, 8, 0));

        this.searchButton=new RoundedButton("Search",35);
        searchButton.setBackground(mustardColor);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFont(new Font("Arial", Font.BOLD, 16));
        searchButton.setPreferredSize(new Dimension(100,40));

        this.searchBorrowRecord=new JTextField();
        searchBorrowRecord.setPreferredSize(new Dimension(345,40));
        searchBorrowRecord.setBackground(mustardColor.darker());
        searchBorrowRecord.setForeground(Color.WHITE);
        searchBorrowRecord.setCaretColor(Color.WHITE);
        searchBorrowRecord.setFont(new Font("Arial", Font.BOLD, 16));

        searchBorrowRecord.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE && c != java.awt.event.KeyEvent.VK_DELETE) {
                    evt.consume();
                }
            }
        });

        searchPanel.add(searchButton);
        searchPanel.add(searchBorrowRecord);


        String[] columns = {"IDProcess","ISBN", "Membership", "HisBorrow", "HisReturn"};
        this.modelRecord = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        this.record = new JTable(modelRecord);
        JScrollPane scrollPane = new JScrollPane(record);

        record.setBackground(mustardColor);
        record.setForeground(Color.WHITE);
        record.setFont(new Font("Arial", Font.PLAIN, 14));
        record.setRowHeight(30);

        record.getTableHeader().setBackground(mustardColor.darker());
        record.getTableHeader().setForeground(Color.WHITE);
        record.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));


        scrollPane.getViewport().setBackground(mustardColor);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        infoRecord = new JPanel(new BorderLayout());
        infoRecord.setOpaque(false);
        infoRecord.add(scrollPane, BorderLayout.CENTER);

        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.setOpaque(false);
        topContainer.add(recordLab, BorderLayout.NORTH);
        topContainer.add(searchPanel, BorderLayout.CENTER);


        rightRecordPanel.add(topContainer, BorderLayout.NORTH);
        rightRecordPanel.add(infoRecord, BorderLayout.CENTER);

        this.add(rightRecordPanel);
    }


    private void workSearchButton(){
        searchButton.addActionListener(e->{
            String searchText = searchBorrowRecord.getText().trim();

            if (searchText.isEmpty()) {
                record.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(null, "Please enter an idProcess to search.");
                return;
            }

            int idProcess = Integer.parseInt(searchText);
            BorrowingRecords borrowRec=library.searchBorrowRecord(idProcess);

            if (borrowRec != null) {

                int rowCount = record.getRowCount();
                int isbnColumnIndex = 0;

                for (int i = 0; i < rowCount; i++) {
                    if (record.getValueAt(i, isbnColumnIndex) != null) {
                        String tableIsbn = record.getValueAt(i, isbnColumnIndex).toString().trim();

                        if (tableIsbn.equals(searchText)) {
                            record.setRowSelectionInterval(i, i);
                            record.scrollRectToVisible(record.getCellRect(i, 0, true));


                            break;
                        }
                    }
                }

            } else {
                record.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(
                        null,
                        "The Process Borrow not found in library",
                        "Not Found",
                        javax.swing.JOptionPane.INFORMATION_MESSAGE
                );
            }

        });
    }

    public void refreshWaitingTable() {
        modelWaiting.setRowCount(0);

        if (library.getWaitingQueue() != null) {
            for (lib.WaitingRequest req : library.getWaitingQueue().getElements()) {
                Object[] rowData = {
                        req.getIsbnBook(),
                        req.getMember().getMembershipNumber(),
                        req.getRequestDate() != null ? req.getRequestDate() : LocalDate.now()
                };
                modelWaiting.addRow(rowData);
            }
        }
    }

    public void refreshRecordTable() {
        modelRecord.setRowCount(0);
        if (library.getBorrowRecords() != null && library.getBorrowRecords().root != null) {
            fillRecordTableInOrder(library.getBorrowRecords().root);
        }
    }


    private void fillRecordTableInOrder(lib.Node<lib.BorrowingRecords> node) {
        if (node == null) {
            return;
        }
        fillRecordTableInOrder(node.left);

        lib.BorrowingRecords rec = node.data;
        Object[] rowData = {
                rec.getIdProcess(),
                rec.getIsbnBook(),
                rec.getMember().getMembershipNumber(),
                rec.getLoanDate(),
                rec.getExpectedReturn()
        };
        modelRecord.addRow(rowData);

        fillRecordTableInOrder(node.right);
    }

}