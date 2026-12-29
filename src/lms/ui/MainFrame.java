package lms.ui;

import lms.model.*;
import lms.service.LibraryController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

public class MainFrame extends JFrame {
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

        JButton addButton = new JButton("Add Item");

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

        memberCombo = new JComboBox<>();

        buttonPanel.add(memberCombo);

        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");

        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);

        southPanel.add(statusLabel, BorderLayout.WEST);
        southPanel.add(buttonPanel, BorderLayout.EAST);

        return southPanel;
    }

    private void refreshMemberCombo(){
        memberCombo.removeAllItems();

        for(Member member : controller.getMembers()){
            String memberInfo = member.getMemberId() + " - " + member.getName();
            memberCombo.addItem(memberInfo);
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
                status = "Borrowed";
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
