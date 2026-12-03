package gui;

import lib.Book;
import lib.Library;
import lib.Member;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelMember extends JPanel {
    Library library;
    PanelMain mainWin;


    JPanel topBar;
    JPanel informationMembers;

    RoundedButton addMember;
    RoundedButton editMember;
    RoundedButton deleteMember;

    JTable infoMember;
    DefaultTableModel model;



    public PanelMember(Library library,PanelMain mainWin) {
        this.library=library;
        this.mainWin=mainWin;

        this.setOpaque(false);
        this.setLayout(new BorderLayout());
        createTopBarPanel();
        createInformationMemberPanel();
        workButtons();

        loadMembersFromLibrary();

    }


    public void createTopBarPanel(){
        this.topBar=new JPanel();
        topBar.setPreferredSize(new Dimension(0,80));
        this.topBar.setOpaque(false);
        this.add(topBar,BorderLayout.NORTH);
        topBar.setLayout(new FlowLayout());

        this.addMember=new RoundedButton("Add",35);
        addMember.setBackground(new Color(211, 150, 77));
        addMember.setForeground(Color.WHITE);
        addMember.setFont(new Font("Arial", Font.BOLD, 20));

        this.editMember=new RoundedButton("Edit",35);
        editMember.setBackground(new Color(211, 150, 77));
        editMember.setForeground(Color.WHITE);
        editMember.setFont(new Font("Arial", Font.BOLD, 20));

        this.deleteMember=new RoundedButton("Delete",35);
        deleteMember.setBackground(new Color(211, 150, 77));
        deleteMember.setForeground(Color.WHITE);
        deleteMember.setFont(new Font("Arial", Font.BOLD, 20));

        topBar.add(addMember);
        topBar.add(editMember);
        topBar.add(deleteMember);

    }


    public void createInformationMemberPanel(){
        this.informationMembers=new JPanel();
        this.informationMembers.setOpaque(false);
        informationMembers.setLayout(new BorderLayout());


        String[] columns = {"MembershipNumber","Name","GraduatingOrNot","NumOfLoanBook"};
        this.model = new DefaultTableModel(columns, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        infoMember = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(infoMember);

        Color mustardColor = new Color(211, 150, 77);

        infoMember.setBackground(mustardColor);
        infoMember.setForeground(Color.WHITE);
        infoMember.setFont(new Font("Arial", Font.PLAIN, 14));
        infoMember.setRowHeight(30);
        informationMembers.add(scrollPane, BorderLayout.CENTER);

        infoMember.getTableHeader().setBackground(mustardColor.darker());
        infoMember.getTableHeader().setForeground(Color.WHITE);
        infoMember.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        scrollPane.getViewport().setBackground(mustardColor);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());


        this.add(informationMembers,BorderLayout.CENTER);
    }


    public void workButtons() {

        addMember.addActionListener(e -> {
            JFrame addInfoMember = new JFrame("Add");
            addInfoMember.setIconImage(new ImageIcon("help\\digitalLibrary.jpg").getImage());
            addInfoMember.setSize(550, 350);
            addInfoMember.setLocationRelativeTo(null);
            addInfoMember.setLayout(new BorderLayout());
            addInfoMember.getContentPane().setBackground(new Color(26, 36, 43));

            JPanel addInfoM= new JPanel();
            addInfoM.setOpaque(false);
            addInfoM.setBackground(new Color(26, 36, 43));
            addInfoM.setLayout(new GridLayout(6, 2, 10, 15));
            addInfoM.setBorder(new EmptyBorder(20, 35, 20, 35));

            Color fieldBg = new Color(211, 150, 77).darker();
            Font fieldFont = new Font("Arial", Font.BOLD, 14);

            JTextField membershipNumber = new JTextField();
            setupFieldStyle(membershipNumber, fieldBg, fieldFont);

            membershipNumber.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyTyped(java.awt.event.KeyEvent evt) {
                    char c = evt.getKeyChar();
                    if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE && c != java.awt.event.KeyEvent.VK_DELETE) {
                        evt.consume();
                    }
                }
            });

            JTextField nameMember = new JTextField();
            setupFieldStyle(nameMember, fieldBg, fieldFont);

            JCheckBox gradOrNot = new JCheckBox("Is Graduated");
            gradOrNot.setOpaque(false);
            gradOrNot.setForeground(Color.WHITE);
            gradOrNot.setFont(new Font("Arial", Font.BOLD, 14));

            RoundedButton confirm = new RoundedButton("Confirm", 0);
            confirm.setBackground(new Color(211, 150, 77));
            confirm.setForeground(Color.WHITE);
            confirm.setFont(new Font("Arial", Font.BOLD, 18));


            addInfoM.add(createRoundedLabel("Enter membership Number : "));
            addInfoM.add(membershipNumber);
            addInfoM.add(createRoundedLabel("Enter name : "));
            addInfoM.add(nameMember);
            addInfoM.add(createRoundedLabel("Graduation Status : "));
            addInfoM.add(gradOrNot);

            addInfoMember.add(addInfoM, BorderLayout.CENTER);
            addInfoMember.add(confirm, BorderLayout.SOUTH);
            addInfoMember.setVisible(true);

            confirm.addActionListener(ev -> {
                String memNum = membershipNumber.getText().trim();
                String name = nameMember.getText().trim();

                if (memNum.isEmpty() || name.isEmpty()) {
                    JOptionPane.showMessageDialog(addInfoMember, "Please fill all fields!");
                    return;
                }

                try {
                    int memNumInt = Integer.parseInt(memNum.replaceAll("[^0-9]", ""));
                    boolean isGraduated = gradOrNot.isSelected();
                    Member newMember = new Member(memNumInt, name, isGraduated);

                    String result = library.addMember(newMember);
                    mainWin.updateTotalMember();

                    if (result.equalsIgnoreCase("Add Success")) {


                        String statusText = newMember.isGraduating() ? "Graduated" : "Student";
                        String[] rowData = {
                                String.valueOf(newMember.getMembershipNumber()),
                                newMember.getName(),
                                statusText
                        };
                        model.addRow(rowData);

                        addInfoMember.dispose();
                        JOptionPane.showMessageDialog(this, "Member info Added successfully!");
                    } else {
                        JOptionPane.showMessageDialog(addInfoMember, "This Membership Number already exists!");
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addInfoMember, "Please enter a valid membership number!");
                }
            });
        });

        editMember.addActionListener(e -> {
            int selectedRow = infoMember.getSelectedRow();
            if (selectedRow != -1) {
                JFrame editInfoMember = new JFrame("Edit Member");
                editInfoMember.setIconImage(new ImageIcon("help\\digitalLibrary.jpg").getImage());
                editInfoMember.setSize(550, 350);
                editInfoMember.setLocationRelativeTo(null);
                editInfoMember.setLayout(new BorderLayout());
                editInfoMember.getContentPane().setBackground(new Color(26, 36, 43));

                JPanel editInfo = new JPanel();
                editInfo.setOpaque(false);
                editInfo.setBackground(new Color(26, 36, 43));

                editInfo.setLayout(new GridLayout(4, 2, 10, 15));
                editInfo.setBorder(new EmptyBorder(20, 35, 20, 35));

                String currentMemNum = infoMember.getValueAt(selectedRow, 0).toString();
                String currentName = infoMember.getValueAt(selectedRow, 1).toString();
                String currentStatus = infoMember.getValueAt(selectedRow, 2).toString(); // "Graduated" أو "Student"

                Color fieldBg = new Color(211, 150, 77).darker();
                Font fieldFont = new Font("Arial", Font.BOLD, 14);


                JTextField nameMember = new JTextField(currentName);
                setupFieldStyle(nameMember, fieldBg, fieldFont);

                JCheckBox gradOrNot = new JCheckBox("Is Graduated");
                gradOrNot.setOpaque(false);
                gradOrNot.setForeground(Color.WHITE);
                gradOrNot.setFont(new Font("Arial", Font.BOLD, 14));

                if (currentStatus.equalsIgnoreCase("Graduated")) {
                    gradOrNot.setSelected(true);
                }

                RoundedButton confirm = new RoundedButton("Confirm", 20);
                confirm.setBackground(new Color(211, 150, 77));
                confirm.setForeground(Color.WHITE);
                confirm.setFont(new Font("Arial", Font.BOLD, 18));


                editInfo.add(createRoundedLabel("Enter name : "));
                editInfo.add(nameMember);
                editInfo.add(createRoundedLabel("Graduation Status : "));
                editInfo.add(gradOrNot);

                editInfoMember.add(editInfo, BorderLayout.CENTER);
                editInfoMember.add(confirm, BorderLayout.SOUTH);
                editInfoMember.setVisible(true);

                confirm.addActionListener(ev -> {
                    String name = nameMember.getText().trim();

                    if (name.isEmpty()) {
                        JOptionPane.showMessageDialog(editInfoMember, "Please fill all fields!");
                        return;
                    }

                    boolean isGraduated = gradOrNot.isSelected();
                    String statusText = isGraduated ? "Graduated" : "Student";

                    library.editMember(Integer.parseInt(currentMemNum),name,isGraduated);

                    model.setValueAt(currentMemNum, selectedRow, 0);
                    model.setValueAt(name, selectedRow, 1);
                    model.setValueAt(statusText, selectedRow, 2);

                    editInfoMember.dispose();
                    JOptionPane.showMessageDialog(this, "Member info updated successfully!");
                });

            } else {
                JOptionPane.showMessageDialog(this, "Please first select the Member you want to edit !");
            }
        });

        deleteMember.addActionListener(e ->
        {
            int selectedRow = infoMember.getSelectedRow();

            if (selectedRow != -1) {
                int dialogResult = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you deleted the member with the number: ",
                        "Confirm deletion",
                        JOptionPane.YES_NO_OPTION
                );

                if (dialogResult == JOptionPane.YES_OPTION) {
                    library.deleteMember(Integer.parseInt((model.getValueAt(selectedRow,0)).toString()));
                    mainWin.updateTotalMember();

                    model.removeRow(selectedRow);

                    JOptionPane.showMessageDialog(this, "The member has been successfully deleted!");
                }

            } else {
                JOptionPane.showMessageDialog(this, "Please first select the member you want to delete from the table!");
            }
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
        field.setBorder(BorderFactory.createLineBorder(new Color(211, 150, 77), 1)); // حواف خردلية ناعمة تناسب الكبسولات
    }


    private void loadMembersFromLibrary() {
        if (library.getMembers() != null && library.getMembers().root != null) {
            populateTable(library.getMembers().root);
        }
    }

    private void populateTable(lib.Node<Member> node) {
        if (node == null) return;

        populateTable(node.left);

        Member m = node.data;
        String statusText = m.isGraduating() ? "Graduated" : "Student";
        String[] rowData = {
                String.valueOf(m.getMembershipNumber()),
                m.getName(),
                statusText,
                String.valueOf(m.getCountLoanBook())
        };
        model.addRow(rowData);

        populateTable(node.right);
    }
    //====================

}