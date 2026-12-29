package lms.ui;

import lms.exception.ItemNotAvailableException;
import lms.exception.MemberNotFoundException;
import lms.model.*;
import lms.service.LibraryController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

public class MainFrame extends JFrame {
    private JButton addButton;
    private JButton borrowButton;
    private JButton returnButton;

    private LibraryController controller;
    private JTable table;
    private DefaultTableModel tableModel;

    private JComboBox<String> typeCombo;
    private JComboBox<String> memberCombo;

    private JTextField idField;
    private JTextField titleField;
    private JTextField detailField;

    private JLabel statusLabel;

    public MainFrame(LibraryController controller){
        this.controller = controller;

        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 460);
        setLocationRelativeTo(null);

        add(createHeading(), BorderLayout.NORTH);
        add(createWestPanel(), BorderLayout.WEST);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createSouthPanel(), BorderLayout.SOUTH);

        refreshTable();
        refreshMemberCombo();
    }

    private JPanel createTablePanel(){
        String columns[] = {"ID", "Title", "Type", "Detail", "Status"};

        tableModel = new DefaultTableModel(columns, 0);

        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel panel = new JPanel(new BorderLayout());

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createFormPanel(){
        JPanel form = new JPanel(
                new GridLayout(0, 2, 6, 8)
        );

        form.setBorder(
                BorderFactory.createTitledBorder("New item")
        );

        typeCombo = new JComboBox<>(
                new String[]{"Book", "DVD", "Magazine"}
        );

        idField = new JTextField();
        titleField = new JTextField();
        detailField = new JTextField();

        addButton = new JButton("Add Item");

        form.add(new JLabel("Type: "));
        form.add(typeCombo);

        form.add(new JLabel("ID: "));
        form.add(idField);

        form.add(new JLabel("Title: "));
        form.add(titleField);

        form.add(new JLabel("Detail: "));
        form.add(detailField);

        form.add(new JLabel(""));
        form.add(addButton);

        addButton.addActionListener(e -> onAdd());
        return form;
    }

    private JPanel createWestPanel(){
        JPanel westpanel = new JPanel(new BorderLayout());

        westpanel.add(
                createFormPanel(),
                BorderLayout.NORTH
        );

        return westpanel;
    }

    private JLabel createHeading(){
        JLabel heading = new JLabel(
                "Library Management System", SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        return heading;
    }

    private JPanel createSouthPanel(){
        JPanel southPanel = new JPanel(new BorderLayout());

        statusLabel = new JLabel("Ready");

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JLabel memberLabel = new JLabel("Member: ");
        memberCombo = new JComboBox<>();

        buttonPanel.add(memberLabel);
        buttonPanel.add(memberCombo);

        borrowButton = new JButton("Borrow");
        returnButton = new JButton("Return");

        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);

        southPanel.add(statusLabel, BorderLayout.WEST);
        southPanel.add(buttonPanel, BorderLayout.EAST);

        borrowButton.addActionListener(e -> onBorrow());
        returnButton.addActionListener(e -> onReturn());
        return southPanel;
    }

    private void refreshMemberCombo(){
        memberCombo.removeAllItems();

        for(Member member : controller.getMembers()){
            String memberInfo = member.getMemberId() + " - " + member.getName();
            memberCombo.addItem(memberInfo);
        }
    }

    private void onAdd(){
        String type = (String) typeCombo.getSelectedItem();
        String id = idField.getText();
        String title = titleField.getText();
        String detail = detailField.getText();

        try{
            controller.addItem(type, id, title, detail);

            idField.setText("");
            titleField.setText("");
            detailField.setText("");

            refreshTable();

            statusLabel.setText("Item added successfully!");
        }catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Invalid Input",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void onBorrow(){
        int selectedRow = table.getSelectedRow();

        if(selectedRow == -1){
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an item first.",
                    "No Item Selected",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        if(memberCombo.getSelectedItem() == null){
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a member",
                    "No Member Selected",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);
        String itemId = tableModel.getValueAt(modelRow, 0).toString();
        String selectedMember = memberCombo.getSelectedItem().toString();
        String memberId = selectedMember.split(" - ", 2)[0];

        try{
            controller.borrow(itemId, memberId);
            statusLabel.setText(itemId + " borrowed by " + memberId);
        }catch(ItemNotAvailableException | MemberNotFoundException e){
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Borrowing Error",
                    JOptionPane.WARNING_MESSAGE
            );
        }finally{
            refreshTable();
        }
    }

    private void onReturn(){
        int selectedRow = table.getSelectedRow();

        if(selectedRow == -1){
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an item first.",
                    "No Item Selected",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);
        String itemId = tableModel.getValueAt(modelRow, 0).toString();

        try{
            controller.giveBack(itemId);
            statusLabel.setText(itemId + " returned successfuly");
        }catch(ItemNotAvailableException | MemberNotFoundException e){
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Return Error",
                    JOptionPane.WARNING_MESSAGE
            );
        }finally{
            refreshTable();
        }
    }

    private void refreshTable(){
        tableModel.setRowCount(0);

        for(LibraryItem item : controller.getItems()){
            String type = "";
            String detail = "";

            if(item instanceof Book){
                Book book = (Book) item;

                type = "Book";
                detail = book.getAuthor();
            }else if(item instanceof DVD){
                DVD dvd = (DVD) item;

                type = "DVD";
                detail = "120 min";
            }else if(item instanceof Magazine){
                type = "Magazine";
                detail = "Issue 42";
            }

            String status;
            if(item.isBorrowed()){
                status = "On loan: " + item.getBorrower().getName();
            }else{
                status = "Available";
            }

            Object[] row = {
                    item.getId(),
                    item.getTitle(),
                    type,
                    detail,
                    status
            };

            tableModel.addRow(row);
        }
    }
}
